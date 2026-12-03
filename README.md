# Sistema de Cotización de Envíos con Polimorfismo en Java

## Descripción

Este proyecto implementa un sistema de cotización de envíos utilizando **programación orientada a objetos, herencia, abstracción y polimorfismo**.

El sistema permite calcular y comparar los costos de transporte de paquetes mediante tres modalidades diferentes:

- **Correo tradicional:** aplica una tarifa base, un costo por kilogramo y un costo por kilómetro reducido mediante un factor de distancia del 85%.
- **Envío express aéreo:** aplica multiplicadores adicionales sobre el peso y la distancia, un multiplicador aéreo de 1,65 y un recargo de seguridad.
- **Transporte marítimo:** contempla una tasa de manipulación portuaria, un factor de distancia variable y un recargo para paquetes que superan los 20 kg.

La clase `CotizadorEnvios` trabaja con objetos de tipo `Transportista`, sin necesitar conocer la subclase específica para calcular cada presupuesto.

## Funcionamiento del programa

El programa realiza las siguientes operaciones:

1. Crea una instancia de `CotizadorEnvios`.
2. Registra tres transportistas con diferentes tarifas y modalidades.
3. Define un paquete de 14,5 kg y una distancia de 1.850 km.
4. Genera una comparativa de precios para las tres modalidades.
5. Realiza una cotización individual utilizando el servicio de envío express aéreo.
6. Muestra los resultados en la consola.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `Transportista` | Clase abstracta que define los atributos, validaciones y métodos comunes de los transportistas. |
| `CorreoTradicional` | Calcula el costo mediante tarifas de correo postal tradicional. |
| `EnvioExpressAereo` | Calcula el costo mediante tarifas aéreas, multiplicadores y recargo de seguridad. |
| `TransporteMaritimo` | Calcula el costo mediante tarifas marítimas, manipulación portuaria y recargos por peso. |
| `CotizadorEnvios` | Genera presupuestos individuales y comparativas entre transportistas. |
| `Main` | Registra los transportistas, configura los envíos y ejecuta las pruebas. |

## Resultados esperados

### Comparativa de envío

Datos del paquete:

- Peso: 14,5 kg.
- Distancia: 1.850 km.

| Transportista | Modalidad | Costo estimado |
|---|---|---:|
| Correo Nacional | Correo postal tradicional | $25.010,00 |
| SkyCargo Express | Mensajería express aérea | $145.233,25 |
| OceanFreight Global | Transporte marítimo de cargas | $15.649,25 |

### Cotización individual

Se realiza una segunda cotización para `SkyCargo Express`:

- Peso: 6 kg.
- Distancia: 900 km.

**Costo estimado: $73.681,00.**

### Resumen de cálculos

- Correo tradicional: $1.500 + $4.640 + $18.870 = $25.010.
- Envío express aéreo: ($4.500 + $17.255 + $31.500) × 1,65 + $2.500 = $145.233,25.
- Transporte marítimo: $3.200 + $1.800 + $2.740,50 + $7.908,75 = $15.649,25.

## Conceptos de programación aplicados

- **Abstracción:** utilización de la clase abstracta `Transportista`.
- **Herencia:** creación de tres modalidades de transporte a partir de una clase base.
- **Polimorfismo:** ejecución de diferentes cálculos mediante el método `calcularCostoEnvio()`.
- **Sobrescritura de métodos:** implementación específica de `calcularCostoEnvio()` y `getModalidad()` en cada subclase.
- **Encapsulamiento:** utilización de atributos privados y protegidos.
- **Colecciones:** utilización de `ArrayList` y `List` para almacenar transportistas.
- **Validación de datos:** comprobación de nombres, tarifas, peso y distancia.
- **Constantes:** utilización de `static final` para definir factores, multiplicadores y recargos.
- **Separación de responsabilidades:** diferenciación entre las reglas de transporte y la generación de presupuestos.

## Tecnologías utilizadas

- Lenguaje: Java.
- Versión mínima: Java 11 (por el uso de `String.isBlank()`).
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `ArrayList` y `List`.
- Programación orientada a objetos (POO).

## Ejecución del proyecto

<img width="1148" height="235" alt="image" src="https://github.com/user-attachments/assets/a8711459-5d35-4ee1-9a0c-e2f243358146" />

## Estructura del proyecto

```text
CotizadorEnvios/
├── src/
│   └── CotizadorEnvios/
│       ├── Transportista.java
│       ├── CorreoTradicional.java
│       ├── EnvioExpressAereo.java
│       ├── TransporteMaritimo.java
│       ├── CotizadorEnvios.java
│       └── Main.java
└── README.md
```

## Objetivo del ejercicio

Comprender cómo aplicar abstracción, herencia y polimorfismo para desarrollar un sistema flexible de cotización de envíos.

El ejercicio demuestra cómo diferentes clases pueden implementar distintas reglas de cálculo utilizando una estructura común, permitiendo comparar modalidades de transporte sin modificar la lógica principal del cotizador.
