import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class SauceDemoTest {
    @Test
    public void compraCompletaTest() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // LOGIN
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // AGREGAR 2 PRODUCTOS
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

        // IR AL CARRITO
        driver.findElement(By.className("shopping_cart_link")).click();

        // CHECKOUT
        driver.findElement(By.id("checkout")).click();

        // FORMULARIO
        driver.findElement(By.id("first-name")).sendKeys("Margiory");
        driver.findElement(By.id("last-name")).sendKeys("Ramirez");
        driver.findElement(By.id("postal-code")).sendKeys("04001");
        driver.findElement(By.id("continue")).click();

        // FINALIZAR COMPRA
        driver.findElement(By.id("finish")).click();

        // VALIDAR MENSAJE
        String mensaje = driver.findElement(By.className("complete-header")).getText();

        Assert.assertTrue(mensaje.contains("Thank you for your order"));

        //driver.quit();
    }
}
