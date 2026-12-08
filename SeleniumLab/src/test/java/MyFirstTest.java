
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyFirstTest {

    WebDriver driver;

    @Test
    public void testLogin() throws Exception {

        driver = new ChromeDriver();

        String page = getClass()
                .getClassLoader()
                .getResource("index.html")
                .toURI()
                .toString();

        driver.get(page);

        driver.manage().window().maximize();

        driver.findElement(By.id("username"))
                .sendKeys("student");

        driver.findElement(By.id("password"))
                .sendKeys("Password123");

        driver.findElement(By.id("login")).click();

        String result = driver.findElement(By.id("result")).getText();

        System.out.println("Login Result: " + result);

        assertTrue(result.contains("Welcome"));

        System.out.println("TEST PASSED!");
    }

    @AfterEach
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}
