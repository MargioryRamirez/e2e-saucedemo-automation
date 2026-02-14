Proyecto: Automatización E2E - SauceDemo

Descripción:
Se implementó una prueba automatizada End-To-End (E2E) del flujo completo de compra en la página https://www.saucedemo.com/.

El flujo automatizado incluye:
- Autenticación con usuario standard_user
- Agregado de dos productos al carrito
- Visualización del carrito
- Proceso de checkout
- Completar formulario de compra
- Finalización de la compra
- Validación del mensaje final: "Thank you for your order!"

Tecnologías utilizadas:
- Java 17
- Selenium WebDriver 4.x
- JUnit 4
- Maven
- ChromeDriver

Estructura del proyecto:
- Clase de prueba: SauceDemoTest
- Uso de Selenium WebDriver para interacción con el navegador
- Uso de JUnit para validación de resultados

Pasos para ejecutar:
1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA o Eclipse.
3. Ejecutar el comando: mvn clean test
   o ejecutar la clase SauceDemoTest desde el IDE.
4. Se abrirá el navegador Chrome y se ejecutará el flujo completo automáticamente.

Resultado esperado:
El test debe finalizar con:
BUILD SUCCESS
Failures: 0
Errors: 0