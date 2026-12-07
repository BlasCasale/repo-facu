# Resolución y rúbrica — Simulacro 1

> **No leer antes de intentar resolver el enunciado.** Este archivo contiene la solución completa y los criterios de corrección.

## Criterios generales de corrección

- Se evalúa el **modelo**, no la prolijidad del dibujo.
- En UML, toda asociación debe tener **cardinalidades en ambos extremos** y **roles** cuando aporten claridad.
- Se penaliza: clases innecesarias, cardinalidades incorrectas, atributos duplicados, herencia donde corresponde composición (o viceversa) y omisión de restricciones temporales.
- En Java se evalúa que el diseño sea **polimórfico**, que **no haya duplicación de lógica** y que se respeten los contratos de los métodos.
- En JUnit se evalúa la **selección de casos** (valores de borde y particiones equivalentes), no la cantidad de tests.
- Cuando un diagrama muestra una asociación con multiplicidad y rol, el atributo de colección que la materializa puede omitirse. En esta resolución se muestra para explicitar la implementación; ambas formas son aceptables si no se contradicen.

---

## Ejercicio 1

### Decisiones de modelado

1. **`Robot` es abstracta.** No existe un robot "genérico" instanciable: todo robot es autónomo o teleoperado. Los atributos comunes (`nombre`, `anioConstruccion`, `peso`, `valorEstimado`) viven en la superclase; cada subclase agrega los suyos.
2. **`RobotAutonomo` y `RobotTeleoperado` heredan de `Robot`.** La diferencia de datos (y, en el sistema completo, de comportamiento) justifica la especialización.
3. **`Equipo` 1 — 0..* `Robot`.** Cada robot pertenece a exactamente un equipo; un equipo puede haber construido cero o más robots. El rol `equipo` va del lado del robot y `robots` del lado del equipo.
4. **`Competencia` 0..* — 0..* `Robot`.** Es una relación muchos-a-muchos: una competencia tiene cero o más robots y un robot puede participar en cero o más competencias. Se agrega la restricción **{las competencias de un mismo robot no se superponen en el tiempo}**.
5. **`Sede` 1 — 0..* `Competencia`.** Cada competencia se realiza en exactamente una sede; una sede puede albergar cero o más competencias a lo largo del tiempo. Se agrega la restricción **{una sede alberga como máximo una competencia en un mismo período}**.
6. **`Competencia` 1 ◆— 1 `Poliza`.** Cada competencia requiere exactamente una póliza y cada póliza se contrata para exactamente una competencia. Se modela como **composición** porque la póliza no tiene sentido de existencia sin la competencia que asegura.
7. **`Poliza` no se asocia directamente a `Robot`.** Los robots cubiertos se obtienen navegando `Poliza → Competencia → robots`. Agregar una asociación directa duplicaría información y permitiría inconsistencias (robots asegurados que no participan de la competencia).
8. **`empresaAseguradora` es un `String`.** El enunciado solo pide el nombre de la empresa; no se requiere gestionar datos de la aseguradora. Si el sistema necesitara múltiples pólizas por empresa o datos de contacto, correspondería una clase `Aseguradora`.
9. **Las fechas son `LocalDate`.** No se modela un `Periodo` como clase aparte porque el enunciado no lo pide; es una mejora posible, no un requisito.
10. **Sin comportamiento.** El diagrama de este ejercicio no lleva métodos: solo clases, atributos, relaciones, roles y cardinalidades.

### Diagrama de clases UML

```plantuml
@startuml
skinparam classAttributeIconSize 0

class Sede {
  - numero : int
  - capacidadMaxima : int
}

class Competencia {
  - nombre : String
  - descripcion : String
  - fechaInicio : LocalDate
  - fechaFin : LocalDate
}

class Poliza {
  - fechaContratacion : LocalDate
  - empresaAseguradora : String
}

abstract class Robot {
  - nombre : String
  - anioConstruccion : int
  - peso : double
  - valorEstimado : double
}

class RobotAutonomo {
  - cantidadSensores : int
  - tipoChasis : String
}

class RobotTeleoperado {
  - tipoControl : String
  - alcanceMaximo : double
}

class Equipo {
  - nombre : String
  - fechaInicioTrayectoria : LocalDate
}

Sede "1" -- "0..*" Competencia : competencias >
Competencia "1" *-- "1" Poliza : poliza >
Competencia "0..*" -- "0..*" Robot : robots >
Robot "0..*" -- "1" Equipo : equipo >
Robot <|-- RobotAutonomo
Robot <|-- RobotTeleoperado

note right of Competencia
  {una sede alberga como máximo
   una competencia por período}
end note
note bottom of Robot
  {las competencias de un robot
   no se superponen en el tiempo}
end note
@enduml
```

### Tabla de relaciones, roles y cardinalidades

| Relación | Rol extremo A | Rol extremo B | Cardinalidad | Justificación |
|---|---|---|---|---|
| `Sede` — `Competencia` | `sede` | `competencias` | 1 — 0..* | Una competencia ocurre en una sola sede; una sede puede recibir varias competencias en distintos períodos. |
| `Competencia` ◆— `Poliza` | `competencia` | `poliza` | 1 — 1 | Toda competencia exige una póliza; la póliza existe para esa competencia. |
| `Competencia` — `Robot` | `competencias` | `robots` | 0..* — 0..* | Un robot puede participar en varias competencias y una competencia admite varios robots. |
| `Robot` — `Equipo` | `robots` | `equipo` | 0..* — 1 | Cada robot tiene un único equipo constructor; un equipo puede construir varios robots. |
| `Robot` ◁— `RobotAutonomo` | — | — | Herencia | Especialización por datos y comportamiento propios. |
| `Robot` ◁— `RobotTeleoperado` | — | — | Herencia | Especialización por datos y comportamiento propios. |

### Cómo el modelo resuelve cada operación

- **Crear competencia en una sede:** se instancia `Competencia` con su `Sede`. La restricción de "una competencia por período" se controla al crear o al consultar.
- **Incorporar robot:** se agrega el robot a `Competencia.robots` solo si `Sede.capacidadMaxima` no está alcanzada por los robots de la competencia en esa fecha.
- **Costo total de la póliza:** `Poliza` conoce su `Competencia`; recorre `competencia.robots` y calcula el costo diario según el tipo concreto (`RobotAutonomo` 0,03 %; `RobotTeleoperado` 0,02 %, +50 % si `alcanceMaximo > 10`) por la cantidad de días del período.
- **Robots de un equipo en una competencia:** se filtran `competencia.robots` por `robot.equipo == equipo`.
- **Trayectoria de un equipo:** se calculan los años completos entre `Equipo.fechaInicioTrayectoria` y la fecha de consulta.
- **Capacidad disponible de una sede:** `Sede.capacidadMaxima` menos la cantidad de robots de la competencia vigente en esa fecha.

### Errores frecuentes (para corregir)

- Poner `Robot` como clase concreta o duplicar sus atributos en las subclases.
- Modelar `Competencia`—`Robot` como 1—0..* (un robot solo puede estar en una competencia).
- Olvidar la restricción de no superposición de períodos.
- Asociar `Poliza` directamente a `Robot` y no a `Competencia`.
- Modelar `Sede`—`Competencia` como 1—1 (una sede solo puede tener una competencia en toda su vida).
- Incluir métodos en este diagrama (el enunciado lo prohíbe).

---

## Ejercicio 2

### Diagnóstico del código original

`PanelSolar` mezcla **tres responsabilidades**:

1. El cálculo de la energía disponible (que depende de la forma del panel).
2. La regla de negocio de la suciedad (`descontarPorSuciedad`).
3. El cálculo de la autonomía (que es común a todo panel).

Si se agrega `PanelCircular` copiando `PanelSolar`, se duplican `descontarPorSuciedad` y `autonomia`; si se agrega un `if` por tipo, se viola OCP y se llena de condicionales. La solución correcta es **Template Method**: la superclase fija el algoritmo de autonomía y deja abstracto solo lo que varía, el **área** del panel.

### Diseño propuesto

- `Panel` (abstracta): atributos comunes `eficiencia` y `estaSucia`; método concreto `autonomia(double)` que usa `energiaDisponible()` y `descontarPorSuciedad()`; método abstracto `area()`.
- `PanelRectangular extends Panel`: `ancho`, `alto`; implementa `area()`. Reemplaza a `PanelSolar`: el nuevo diseño distingue por **forma**, no por tipo de energía, y el nombre anterior era ambiguo.
- `PanelCircular extends Panel`: `radio`; implementa `area()`.
- `Instalacion`: `domicilio` y `List<Panel> paneles`; `agregarPanel(Panel)` y `autonomia(double)` que suma las autonomías de todos los paneles.

### Diagrama de clases UML

```plantuml
@startuml
skinparam classAttributeIconSize 0

class Instalacion {
  - domicilio : String
  - paneles : List~Panel~
  + Instalacion(domicilio : String)
  + agregarPanel(panel : Panel) : void
  + autonomia(consumoDiario : double) : int
}

abstract class Panel {
  - eficiencia : double
  - estaSucia : boolean
  + Panel(eficiencia : double, estaSucia : boolean)
  # area() : double
  - energiaDisponible() : double
  - descontarPorSuciedad(dias : int) : int
  + autonomia(consumoDiario : double) : int
}

class PanelRectangular {
  - ancho : double
  - alto : double
  + PanelRectangular(ancho : double, alto : double, eficiencia : double, estaSucia : boolean)
  # area() : double
}

class PanelCircular {
  - radio : double
  + PanelCircular(radio : double, eficiencia : double, estaSucia : boolean)
  # area() : double
}

Instalacion "1" o-- "0..*" Panel : paneles >
Panel <|-- PanelRectangular
Panel <|-- PanelCircular
@enduml
```

### Implementación Java

```java
public abstract class Panel {
    private double eficiencia;
    private boolean estaSucia;

    public Panel(double eficiencia, boolean estaSucia) {
        this.eficiencia = eficiencia;
        this.estaSucia = estaSucia;
    }

    protected abstract double area();

    private double energiaDisponible() {
        return this.area() * 1000 * this.eficiencia;
    }

    private int descontarPorSuciedad(int dias) {
        if (this.estaSucia)
            return Math.max(0, dias - 1);
        return dias;
    }

    public int autonomia(double consumoDiario) {
        int base = (int) (this.energiaDisponible() / consumoDiario);
        return this.descontarPorSuciedad(base);
    }
}
```

```java
public class PanelRectangular extends Panel {
    private double ancho;
    private double alto;

    public PanelRectangular(double ancho, double alto, double eficiencia, boolean estaSucia) {
        super(eficiencia, estaSucia);
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    protected double area() {
        return this.ancho * this.alto;
    }
}
```

```java
public class PanelCircular extends Panel {
    private double radio;

    public PanelCircular(double radio, double eficiencia, boolean estaSucia) {
        super(eficiencia, estaSucia);
        this.radio = radio;
    }

    @Override
    protected double area() {
        return Math.PI * this.radio * this.radio;
    }
}
```

```java
import java.util.ArrayList;
import java.util.List;

public class Instalacion {
    private String domicilio;
    private List<Panel> paneles;

    public Instalacion(String domicilio) {
        this.domicilio = domicilio;
        this.paneles = new ArrayList<>();
    }

    public void agregarPanel(Panel panel) {
        this.paneles.add(panel);
    }

    public int autonomia(double consumoDiario) {
        int total = 0;
        for (Panel panel : this.paneles) {
            total += panel.autonomia(consumoDiario);
        }
        return total;
    }
}
```

> Alternativa con Streams (válida y equivalente):
> ```java
> public int autonomia(double consumoDiario) {
>     return this.paneles.stream()
>         .mapToInt(panel -> panel.autonomia(consumoDiario))
>         .sum();
> }
> ```

### Justificación SOLID

- **SRP:** `Panel` encapsula el algoritmo común; cada subclase solo calcula su área; `Instalacion` solo coordina la colección.
- **OCP:** agregar `PanelTriangular` es crear una subclase nueva, sin tocar `Panel` ni `Instalacion`.
- **LSP:** cualquier `Panel` puede usarse donde se espera `Panel`; `Instalacion` no necesita `instanceof` ni casts.
- **DIP:** `Instalacion` depende de la abstracción `Panel`, no de `PanelRectangular` ni `PanelCircular`.
- **Sin duplicación:** `energiaDisponible`, `descontarPorSuciedad` y `autonomia` se escriben una sola vez.

### Casos borde y decisiones

- **`consumoDiario <= 0`:** el código original divide por cero o produce resultados sin sentido. Se mantiene el comportamiento original por fidelidad al refactor, pero se documenta la precondición `consumoDiario > 0`. En una versión robusta: `if (consumoDiario <= 0) throw new IllegalArgumentException("consumoDiario debe ser positivo");`.
- **`eficiencia` fuera de `[0, 1]`:** el enunciado la define en ese rango; no se valida para no cambiar el contrato original.
- **Redondeo:** `(int)` trunca hacia cero. Para valores positivos equivale a `Math.floor`; se conserva el casteo original.
- **Panel sucio con autonomía 0:** `Math.max(0, dias - 1)` evita valores negativos; es correcto.
- **Lista vacía:** `autonomia` devuelve `0`, que es coherente con "sumatoria de las autonomías".

---

## Ejercicio 3

### Respuestas

| # | Respuesta | Justificación |
|---|-----------|---------------|
| 1 | **Solo (B)** | En (A) el tipo está fijado por la clase del objeto: para pasar de `EmpleadoRelacionDeDependencia` a `EmpleadoContratado` hay que crear otra instancia (cambia la identidad). En (B) se cambia el valor de `esContratado` sobre el mismo objeto. |
| 2 | **Ninguno** | En (A) toda instancia concreta es de una de las dos subclases; `Empleado` es abstracta. En (B) `esContratado` es `boolean`: solo hay dos estados posibles. Ningún modelo permite un tercer tipo. |
| 3 | **Solo (A)** | Cada subclase redefine `sueldoBasico()` (override). En (B) hay un único método con lógica condicional; no hay especialización. |
| 4 | **Solo (B)** | En (A) `categoria` vive en `EmpleadoRelacionDeDependencia`; con una variable de tipo `Empleado` no se puede acceder sin cast. En (B) `categoria` está en `Empleado` y se consulta siempre. |
| 5 | **Ambos** | (A) declara los atributos comunes una sola vez en la superclase abstracta. (B) tiene una sola clase, así que no hay duplicación entre tipos. |
| 6 | **Solo (A)** | Agregar un tipo es crear una subclase nueva (OCP). En (B) hay que modificar `Empleado` (nuevo atributo, cambiar el `boolean` por un enum, o agregar otro flag). |
| 7 | **Solo (A)** | `EmpleadoContratado` es subtipo de `Empleado`; la asignación es válida por polimorfismo de subtipos. En (B) esa clase no existe. |
| 8 | **Solo (A)** | Como el tipo es la clase, cambiar de tipo obliga a instanciar otro objeto. En (B) se muta el estado del mismo objeto. |
| 9 | **Solo (B)** | En (A) el cliente invoca `sueldoBasico()` y el **despacho dinámico** elige la implementación; no hay `if` por tipo. En (B) el único método debe preguntar `if (esContratado)`. |
| 10 | **Solo (A)** | En (A) `Empleado` es abstracta y se instancia directamente `EmpleadoContratado`. En (B) `Empleado` es concreta y hay que instanciarla para probar la rama de contratado. |

### Conceptos que evalúa

- **Herencia vs. estado:** (A) modela el tipo con la clase; (B) lo modela con un atributo. Ninguno es "mejor" en abstracto: depende de si el tipo cambia en runtime y de si se necesita especialización.
- **Identidad:** en (A) cambiar de tipo implica cambiar de objeto; en (B) se conserva la identidad.
- **Polimorfismo y despacho dinámico:** (A) lo usa; (B) lo reemplaza por condicionales.
- **OCP:** (A) permite extender con subclases; (B) obliga a modificar la clase existente.
- **LSP:** en (A) las subclases son sustituibles por `Empleado`; en (B) no hay jerarquía.
- **Testabilidad:** (A) permite probar cada tipo por separado; (B) obliga a construir un `Empleado` y configurar su estado.

---

## Ejercicio 4

### 4.1 Constructores

```java
public class Bateria {
    private double capacidadKWh;
    private double carga;
    private double potenciaEnReposoKW;

    public Bateria(double capacidadKWh, double carga, double potenciaEnReposoKW) {
        this.capacidadKWh = capacidadKWh;
        this.carga = carga;
        this.potenciaEnReposoKW = potenciaEnReposoKW;
    }

    public double getPotenciaEnReposoKW() {
        return this.potenciaEnReposoKW;
    }
}
```

```java
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Dron {
    private String nombre;
    private int anioFabricacion;
    private Bateria bateria;
    private List<Operador> operadores;

    public Dron(String nombre, int anioFabricacion, Bateria bateria) {
        this.nombre = nombre;
        this.anioFabricacion = anioFabricacion;
        this.bateria = bateria;
        this.operadores = new ArrayList<>();
    }

    public void agregarOperador(Operador operador) {
        this.operadores.add(operador);
    }

    public double consumoPorHora(LocalDate fecha, double horas) {
        double factorAntiguedad = 1 + this.porcentajePorAntiguedad(fecha) / 100.0;
        return horas * (this.bateria.getPotenciaEnReposoKW()
                + this.consumoDispositivos() * factorAntiguedad);
    }

    public double porcentajePorAntiguedad(LocalDate fecha) {
        int antiguedad = fecha.getYear() - this.anioFabricacion;
        if (antiguedad < 5)
            return 5;
        if (antiguedad <= 10)
            return 10;
        return 20;
    }

    protected abstract double consumoDispositivos();
}
```

```java
import java.util.ArrayList;
import java.util.List;

public class DronDeVigilancia extends Dron {
    private List<Camara> camaras;

    public DronDeVigilancia(String nombre, int anioFabricacion, Bateria bateria) {
        super(nombre, anioFabricacion, bateria);
        this.camaras = new ArrayList<>();
    }

    public void agregarCamara(Camara camara) {
        this.camaras.add(camara);
    }

    @Override
    protected double consumoDispositivos() {
        return this.camaras.stream()
            .mapToDouble(Camara::getPotenciaKW)
            .sum();
    }

    public double promedioFrecuenciaCamaras(double menor, double mayor) {
        return this.camaras.stream()
            .mapToDouble(Camara::getFrecuenciaGHz)
            .filter(frecuencia -> frecuencia >= menor && frecuencia <= mayor)
            .average()
            .orElse(0);
    }
}
```

```java
public class Camara {
    private double frecuenciaGHz;
    private double potenciaKW;

    public Camara(double frecuenciaGHz, double potenciaKW) {
        this.frecuenciaGHz = frecuenciaGHz;
        this.potenciaKW = potenciaKW;
    }

    public double getFrecuenciaGHz() {
        return this.frecuenciaGHz;
    }

    public double getPotenciaKW() {
        return this.potenciaKW;
    }
}
```

> `DronDeReparto` y `Sensor` completan el diseño:
> ```java
> public class DronDeReparto extends Dron {
>     private List<Sensor> sensores;
>
>     public DronDeReparto(String nombre, int anioFabricacion, Bateria bateria) {
>         super(nombre, anioFabricacion, bateria);
>         this.sensores = new ArrayList<>();
>     }
>
>     public void agregarSensor(Sensor sensor) {
>         this.sensores.add(sensor);
>     }
>
>     @Override
>     protected double consumoDispositivos() {
>         return this.sensores.stream()
>             .mapToDouble(Sensor::getPotenciaKW)
>             .sum();
>     }
> }
> ```
> ```java
> public class Sensor {
>     private double potenciaKW;
>
>     public Sensor(double potenciaKW) {
>         this.potenciaKW = potenciaKW;
>     }
>
>     public double getPotenciaKW() {
>         return this.potenciaKW;
>     }
> }
> ```

### 4.2 Instanciación

```java
Bateria bateria = new Bateria(80, 1.0, 1.5);
DronDeVigilancia condor = new DronDeVigilancia("Cóndor-1", 2018, bateria);
condor.agregarCamara(new Camara(2.4, 0.4));
condor.agregarOperador(new Operador("Juan", "Pérez"));
condor.agregarOperador(new Operador("María", "Gómez"));
```

- `80` es la capacidad en kWh.
- `1.0` es el nivel de carga (batería llena); el enunciado no lo especifica, se elige un valor válido.
- `1.5` es la potencia en reposo en kW.
- La cámara tiene `2.4` GHz de frecuencia y `0.4` kW de potencia.

### 4.3 Método con Streams

```java
public double promedioFrecuenciaCamaras(double menor, double mayor) {
    return this.camaras.stream()
        .mapToDouble(Camara::getFrecuenciaGHz)
        .filter(frecuencia -> frecuencia >= menor && frecuencia <= mayor)
        .average()
        .orElse(0);
}
```

- `mapToDouble` convierte cada cámara en su frecuencia.
- `filter` deja solo las frecuencias del rango **inclusivo** `[menor, mayor]`.
- `average()` devuelve `OptionalDouble`; si no hay cámaras en el rango, `orElse(0)` evita una excepción y devuelve `0`.
- **Decisión documentada:** el enunciado no define el resultado para un rango vacío. Devolver `0` es una elección explícita; otra válida sería `Double.NaN` o lanzar una excepción. Lo importante es que el alumno la justifique.

### 4.4 Tests JUnit

```java
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DronTest {
    private Dron dron;

    @BeforeEach
    void setUp() {
        Bateria bateria = new Bateria(100, 1.0, 1.0);
        this.dron = new DronDeVigilancia("Test", 2020, bateria);
    }

    @Test
    void testAntiguedadCeroAnios() {
        assertEquals(5.0, this.dron.porcentajePorAntiguedad(LocalDate.of(2020, 6, 1)));
    }

    @Test
    void testAntiguedadCuatroAnios() {
        assertEquals(5.0, this.dron.porcentajePorAntiguedad(LocalDate.of(2024, 12, 31)));
    }

    @Test
    void testAntiguedadCincoAnios() {
        assertEquals(10.0, this.dron.porcentajePorAntiguedad(LocalDate.of(2025, 1, 1)));
    }

    @Test
    void testAntiguedadSieteAnios() {
        assertEquals(10.0, this.dron.porcentajePorAntiguedad(LocalDate.of(2027, 6, 1)));
    }

    @Test
    void testAntiguedadDiezAnios() {
        assertEquals(10.0, this.dron.porcentajePorAntiguedad(LocalDate.of(2030, 12, 31)));
    }

    @Test
    void testAntiguedadOnceAnios() {
        assertEquals(20.0, this.dron.porcentajePorAntiguedad(LocalDate.of(2031, 1, 1)));
    }
}
```

### Justificación de los casos de prueba

Particiones equivalentes:

| Partición | Antigüedad | Resultado esperado |
|---|---|---|
| Menor a 5 años | `[0, 4]` | 5 % |
| Entre 5 y 10 inclusive | `[5, 10]` | 10 % |
| Mayor a 10 años | `[11, ∞)` | 20 % |

Valores de borde: **4/5** y **10/11**. Se prueban ambos lados de cada borde, más un valor interior de cada partición (0, 7) para cubrir el comportamiento típico. No alcanza con probar solo 5 y 10: hay que probar el año anterior y el posterior para detectar errores de `<` vs. `<=`.

### Casos borde y errores frecuentes

- Usar `fecha.getYear() - anioFabricacion` (diferencia de años) y no `Period.between(...).getYears()`: el enunciado define la antigüedad por año calendario.
- Confundir "entre 5 y 10 inclusive" con `antiguedad < 10`: el 10 debe devolver 10 %.
- Devolver el porcentaje como fracción (`0.05`) cuando el contrato dice `5` (%); en `consumoPorHora` se divide por 100.
- En `promedioFrecuenciaCamaras`, olvidar el `orElse` y romper con un rango vacío.
- En los tests, usar `assertTrue` con comparaciones de `double` en lugar de `assertEquals` con el valor esperado.

---

## Rúbrica de corrección (100 puntos)

| Ejercicio | Puntos | Criterios |
|---|---:|---|
| 1 | 25 | Clases y atributos correctos (8) · herencia/abstracción (4) · relaciones y roles (6) · cardinalidades (5) · restricciones/notas (2) |
| 2 | 25 | Diagnóstico de la duplicación (4) · diseño polimórfico/Template Method (6) · UML completo con métodos y constructores (5) · implementación Java correcta (8) · colección y suma de autonomías (2) |
| 3 | 25 | 10 afirmaciones × 2,5 puntos (se corrige solo la marca; la justificación es para estudio) |
| 4 | 25 | Constructores (6) · instanciación completa (5) · Streams correcto (6) · tests JUnit con bordes y particiones (8) |

### Condiciones de aprobación

- Los **4 ejercicios** deben estar resueltos (aunque sea parcialmente).
- No se califica un ejercicio en blanco.
- En el Ejercicio 1, un diagrama sin cardinalidades o sin roles no puede superar el 50 % del puntaje.
- En el Ejercicio 2, si la solución sigue usando `if` por tipo o duplica `autonomia`, no puede superar el 40 %.
- En el Ejercicio 4, si los tests no cubren los bordes 4/5 y 10/11, se descuentan al menos 4 puntos.



