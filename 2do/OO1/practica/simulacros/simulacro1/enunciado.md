# Examen parcial — Orientación a Objetos I — Simulacro 1

**Apellido y Nombre:** ____________________________________  
**Nro Alumno:** ____________________

## Comentarios generales

- En cada hoja, escriba apellido, nombre, legajo o dni, y número de hoja / total de hojas entregadas.
- Tenga en cuenta que los 4 ejercicios son **requeridos para aprobar**. No deje ningún blanco.
- Debe entregar al menos una hoja con sus datos, aunque no haya completado todo lo pedido.
- Entregue todas las hojas del enunciado junto con su resolución.

---

## Ejercicio 1

Se desea desarrollar un sistema para gestionar competencias de robótica educativa. Para organizar una competencia se elige un nombre, se redacta una descripción y se establece el período durante el cual estará abierta al público, indicando su fecha de inicio y su fecha de finalización.

En una competencia pueden participar robots de distintas categorías. Al registrar un robot se indica su nombre, el año de construcción, su peso en kilogramos y su valor estimado. Al registrar un robot autónomo se indica, además, la cantidad de sensores que posee y el tipo de chasis (por ejemplo, `"oruga"` o `"rueda"`). Al registrar un robot teleoperado se indica el tipo de control remoto y su alcance máximo en metros. Cada robot pertenece a un único equipo, aunque un mismo equipo puede construir robots de distintos tipos. De cada equipo se sabe su nombre y la fecha en que comenzó a participar en competencias, a partir de la cual se calculan sus años de trayectoria. Los robots pueden participar en distintas competencias siempre y cuando no se superpongan los períodos.

Las sedes se identifican por un número y admiten una cantidad máxima de robots. Cada competencia se realiza en una única sede y una sede puede albergar solo una competencia en un período dado.

Para realizar una competencia es necesario contratar una póliza que cubra todos los robots participantes durante los días de su duración, incluyendo la fecha de inicio y la fecha de finalización. El costo diario de asegurar un robot autónomo equivale al 0,03 % de su valor estimado. El de un robot teleoperado equivale al 0,02 % de su valor estimado, con un incremento del 50 % si su alcance máximo supera los 10 metros. De la póliza contratada para una competencia se requiere la fecha de contratación y la empresa aseguradora.

El sistema debe permitir realizar las siguientes operaciones:

- **Crear una competencia en una sede:** dados su nombre, descripción y fechas de inicio y finalización, y la sede donde se realizará.
- **Incorporar un robot a una competencia:** dados un robot y una competencia, agrega el robot a la competencia verificando que la sede tenga capacidad disponible.
- **Calcular el costo total de la póliza de una competencia:** obtener el importe necesario para asegurar todos los robots incluidos durante toda la duración de la competencia.
- **Consultar los robots de un equipo en una competencia:** obtener los robots de un determinado equipo que forman parte de una competencia.
- **Consultar la trayectoria de un equipo:** obtener sus años completos de trayectoria a la fecha de consulta.
- **Consultar la capacidad disponible de una sede:** dada una sede y una fecha, obtener la cantidad de lugares disponibles para incorporar robots, considerando su capacidad máxima y la cantidad de robots que forman parte de la competencia en esa fecha.

**Tarea:** Realice un diagrama de clases UML donde identifique las clases del dominio, sus atributos y las relaciones con sus roles y cardinalidades, según corresponda. **No debe incluir comportamiento.**

**NOTA:** Asegúrese de que el modelo propuesto permita resolver todas las funcionalidades solicitadas.

---

## Ejercicio 2

Se tiene un sistema que permite estimar la autonomía energética de una instalación solar de un domicilio. Actualmente la `Instalacion` tiene un `PanelSolar` rectangular, que cuenta con un ancho y un alto en metros, una eficiencia entre 0 y 1, y un indicador de si está sucio. La autonomía de la `Instalacion` se calcula para un consumo diario en Wh determinado, tomando como energía disponible la energía diaria del panel multiplicada por su eficiencia. La energía diaria de un panel rectangular en Wh es el ancho multiplicado por el alto, multiplicado por 1000 Wh/m². La autonomía del `PanelSolar` es la energía disponible dividida por el consumo diario, redondeada hacia abajo, y se le resta un día si el panel está sucio, nunca quedando por debajo de cero.

```java
public class Instalacion {
    private String domicilio;
    private PanelSolar panel;

    public Instalacion(String domicilio, PanelSolar panel) {
        this.domicilio = domicilio;
        this.panel = panel;
    }

    public int autonomia(double consumoDiario) {
        return panel.autonomia(consumoDiario);
    }
}
```

```java
public class PanelSolar {
    private double ancho;
    private double alto;
    private double eficiencia;
    private boolean estaSucia;

    public PanelSolar(double ancho, double alto, double eficiencia, boolean estaSucia) {
        this.ancho = ancho;
        this.alto = alto;
        this.eficiencia = eficiencia;
        this.estaSucia = estaSucia;
    }

    private double energiaDisponible() {
        double area = this.ancho * this.alto;
        return area * 1000 * this.eficiencia;
    }

    private int descontarPorSuciedad(int dias) {
        if (estaSucia)
            return Math.max(0, dias - 1);
        return dias;
    }

    public int autonomia(double consumoDiario) {
        int base = (int) (this.energiaDisponible() / consumoDiario);
        return this.descontarPorSuciedad(base);
    }
}
```

Se desea agregar un nuevo tipo de panel circular, que cuenta con un radio en metros, un nivel de eficiencia entre 0 y 1 y un indicador de si está sucio. La energía diaria disponible de un panel circular en Wh es π multiplicado por el radio al cuadrado, multiplicado por 1000 Wh/m² y por la eficiencia. La autonomía se calcula para un consumo diario determinado de la misma forma que en el panel rectangular, tomando la energía disponible, dividiéndola por el consumo, redondeando hacia abajo y restando un día si el panel está sucio.

Además, se requiere que una instalación pueda tener múltiples paneles, rectangulares o circulares, conectados en cascada, de modo que la energía de todos se suma. La autonomía de una instalación para un consumo diario es la sumatoria de las autonomías de todos sus paneles.

**Tareas:**

1. Rediseñe lo necesario para permitir que la clase `Instalacion` tenga una colección de paneles, que pueden ser rectangulares o circulares, evitando duplicación de código y calculando la autonomía polimórficamente. Aplique los conceptos vistos en la materia. Realice un diagrama de clases UML completo de su diseño (incluyendo los métodos y constructores).
2. Implemente en Java todos los métodos necesarios para resolver la funcionalidad solicitada, respetando el diseño propuesto. No es necesario implementar los constructores ni aquellos métodos que no intervengan en la resolución de dicha funcionalidad.

---

## Ejercicio 3

A continuación se presentan dos posibles modelos para un sistema de empleados de una empresa.

**Modelo (A)**

```plantuml
@startuml
skinparam classAttributeIconSize 0

abstract class Empleado {
  - nombre : String
  - apellido : String
  - fechaIngreso : LocalDate
  + sueldoBasico() : double
}

class EmpleadoRelacionDeDependencia {
  - categoria : String
  + sueldoBasico() : double
}

class EmpleadoContratado {
  - montoPorHora : double
  - horasTrabajadas : int
  + sueldoBasico() : double
}

Empleado <|-- EmpleadoRelacionDeDependencia
Empleado <|-- EmpleadoContratado
@enduml
```

**Modelo (B)**

```plantuml
@startuml
skinparam classAttributeIconSize 0

class Empleado {
  - nombre : String
  - apellido : String
  - fechaIngreso : LocalDate
  - esContratado : boolean
  - categoria : String
  - montoPorHora : double
  - horasTrabajadas : int
  + sueldoBasico() : double
}
@enduml
```

**Tarea:** Marque con una sola X la opción que considere correcta para cada afirmación.

| # | Afirmación | Solo (A) | Solo (B) | Ambos | Ninguno |
|---|------------|:--------:|:--------:|:-----:|:-------:|
| 1 | Permite cambiar, en tiempo de ejecución, a un empleado de relación de dependencia a contratado conservando la identidad del objeto. | | | | |
| 2 | Permite tener un empleado que no sea ni de relación de dependencia ni contratado. | | | | |
| 3 | Permite que cada tipo de empleado defina su propia versión de `sueldoBasico()`. | | | | |
| 4 | Permite consultar la `categoria` de cualquier empleado sin conocer su tipo concreto. | | | | |
| 5 | Evita duplicar la declaración de los atributos comunes (`nombre`, `apellido`, `fechaIngreso`) entre los tipos de empleado. | | | | |
| 6 | Permite incorporar un nuevo tipo de empleado creando una nueva subclase de `Empleado`, sin modificar las clases existentes. | | | | |
| 7 | Una instancia de `EmpleadoContratado` puede asignarse a una variable de tipo `Empleado`. | | | | |
| 8 | Para cambiar el tipo de un empleado es necesario crear una nueva instancia. | | | | |
| 9 | El cálculo de `sueldoBasico()` requiere una estructura condicional (`if`) que consulte el tipo de empleado. | | | | |
| 10 | Permite probar el cálculo del sueldo de un empleado contratado sin instanciar la clase `Empleado`. | | | | |

---

## Ejercicio 4

Una empresa administra una flota de drones. Cada dron tiene un nombre, un año de fabricación y una batería. La batería tiene una capacidad en kWh, un nivel de carga expresado como fracción entre 0 y 1, y una potencia en reposo expresada en kW. Los drones de vigilancia tienen cámaras; cada cámara tiene una frecuencia en GHz y una potencia en kW. Los drones de reparto tienen sensores; cada sensor tiene una potencia en kW. Los drones pueden tener operadores; de cada operador se conoce su nombre y apellido.

El consumo por hora de un dron permite calcular el consumo de energía en kWh a partir de la cantidad de horas de funcionamiento en una fecha dada. El consumo se obtiene multiplicando las horas por la potencia total del dron: la potencia en reposo de la batería más la potencia de sus dispositivos. Como los dispositivos consumen más a medida que el dron es más antiguo, la potencia de los dispositivos se incrementa según el porcentaje de antigüedad que devuelve `porcentajePorAntiguedad(fecha)`.

El porcentaje de antigüedad se calcula según las siguientes reglas: si el dron tiene menos de 5 años, devuelve el número `5` (es decir, 5 %); si tiene entre 5 y 10 años inclusive, devuelve el número `10` (10 %); si tiene más de 10 años, devuelve el número `20` (20 %). La antigüedad se calcula como la diferencia entre el año de la fecha de consulta y el año de fabricación del dron.

```plantuml
@startuml
skinparam classAttributeIconSize 0

abstract class Dron {
  - nombre : String
  - anioFabricacion : int
  - bateria : Bateria
  - operadores : List~Operador~
  + Dron(nombre : String, anioFabricacion : int, bateria : Bateria)
  + agregarOperador(operador : Operador) : void
  + consumoPorHora(fecha : LocalDate, horas : double) : double
  + porcentajePorAntiguedad(fecha : LocalDate) : double
  # consumoDispositivos() : double
}

class DronDeVigilancia {
  - camaras : List~Camara~
  + DronDeVigilancia(nombre : String, anioFabricacion : int, bateria : Bateria)
  + agregarCamara(camara : Camara) : void
  + promedioFrecuenciaCamaras(menor : double, mayor : double) : double
  # consumoDispositivos() : double
}

class DronDeReparto {
  - sensores : List~Sensor~
  + DronDeReparto(nombre : String, anioFabricacion : int, bateria : Bateria)
  + agregarSensor(sensor : Sensor) : void
  # consumoDispositivos() : double
}

class Bateria {
  - capacidadKWh : double
  - carga : double
  - potenciaEnReposoKW : double
  + Bateria(capacidadKWh : double, carga : double, potenciaEnReposoKW : double)
  + getPotenciaEnReposoKW() : double
}

class Camara {
  - frecuenciaGHz : double
  - potenciaKW : double
  + Camara(frecuenciaGHz : double, potenciaKW : double)
  + getFrecuenciaGHz() : double
  + getPotenciaKW() : double
}

class Sensor {
  - potenciaKW : double
  + Sensor(potenciaKW : double)
  + getPotenciaKW() : double
}

class Operador {
  - nombre : String
  - apellido : String
  + Operador(nombre : String, apellido : String)
}

Dron <|-- DronDeVigilancia
Dron <|-- DronDeReparto
Dron "1" *-- "1" Bateria : bateria >
Dron "0..*" o-- "0..*" Operador : operadores >
DronDeVigilancia "1" o-- "0..*" Camara : camaras >
DronDeReparto "1" o-- "0..*" Sensor : sensores >
@enduml
```

**Tareas:**

1. Implemente en Java los constructores de las clases `Bateria`, `Dron`, `DronDeVigilancia` y `Camara`, respetando el diagrama.
2. Muestre cómo instanciar un objeto `DronDeVigilancia` llamado `Cóndor-1`, fabricado en 2018, con una batería de capacidad 80 kWh, con 0.4 kW por cámara, 1.5 kW en reposo y una cámara de 2.4 GHz. Asocie al dron los operadores Juan y María.
3. Implemente en la clase `DronDeVigilancia` el método `promedioFrecuenciaCamaras(double menor, double mayor)` que retorna el promedio de las frecuencias en GHz de las cámaras cuya frecuencia se encuentra en el rango `[menor, mayor]`. Utilice Streams.
4. Implemente utilizando JUnit una clase de test para evaluar el método `porcentajePorAntiguedad` de `Dron`. Seleccione los casos de prueba teniendo en cuenta los conceptos de valores de borde y particiones equivalentes vistos en la teoría.

---

**Fin del enunciado.**
