# Sistema de Gestión de Facturación - AppEmpresa 🚀

Este proyecto es una aplicación de consola robusta desarrollada en **Java 17**, diseñada para gestionar la contratación de servicios de telecomunicaciones y el cálculo automatizado de costos para clientes.

## 🏗️ Arquitectura y Diseño

El sistema se basa en principios de **Clean Code** y **Programación Orientada a Objetos**, destacando:

* **Polimorfismo:** La clase abstracta `Servicios` permite que `Internet`, `Telefonia` y `Television` definan sus propios costos, permitiendo al sistema extenderse fácilmente a nuevos productos.
* **Inyección de Dependencias:** La lógica de notificación (`Notificator`) se inyecta en la clase de cálculo, facilitando el desacoplamiento.
* **Persistencia en Memoria:** Uso de `HashMap` en `GestionClientes` para simular una base de datos con IDs autoincrementales.

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17
* **Gestor de Dependencias:** Maven
* **Testing:** JUnit 5 (Jupiter) & Mockito
* **Documentación:** JavaDoc integrado en todo el código fuente.

## 🧪 Estrategia de Pruebas Automatizadas

El proyecto cuenta con una suite de pruebas profesional que garantiza la fiabilidad del cálculo:

1.  **Fixtures (`@BeforeEach`):** Configuración automática del entorno antes de cada test.
2.  **Mocks de Comportamiento:** Uso de `@Mock` para simular la interfaz `Notificator`, permitiendo validar que los mensajes se envíen correctamente sin necesidad de una implementación real.
3.  **Organización Jerárquica:** Uso de `@Nested` para agrupar pruebas de cálculo mensual y valores por defecto.
4.  **Suite de Pruebas:** Clase `SuiteAppEmpresa` que permite ejecutar todos los tests del proyecto con un solo comando.

## 🚀 Instalación y Uso

### Requisitos
* Java JDK 17 o superior.
* Maven 3.6.3 o superior.

### Ejecución de Tests
Para validar el sistema y asegurar que no haya regresiones:
```bash
mvn clean test