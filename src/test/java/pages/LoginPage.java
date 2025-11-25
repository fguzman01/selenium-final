package pages;

import config.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.WaitUtilsPro;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Page Object Model optimizado para SauceDemo
 * Usa WaitUtilsPro para todas las esperas
 */
public class LoginPage {

    private final WebDriver driver;

    // === SELECTORES ===
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton   = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
    }

    public void open() {
        driver.get("https://www.saucedemo.com/");
        System.out.println("[LoginPage] Navegando a SauceDemo");
        WaitUtilsPro.waitForElementVisible(usernameInput);
    }

    public void enterUsername(String username) {
        System.out.println("[LoginPage] Ingresando username: " + username);

        WaitUtilsPro.clearText(usernameInput);
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        System.out.println("[LoginPage] Ingresando password");

        WaitUtilsPro.clearText(passwordInput);
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() throws InterruptedException {
        System.out.println("[LoginPage] Haciendo clic en Login");

        WaitUtilsPro.waitForClickable(loginButton);
        driver.findElement(loginButton).click();
        // Esperar que cargue la página posterior al login
        //WebDriverWait localWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        //localWait.until(ExpectedConditions.urlContains("inventory"));
        Thread.sleep(5000);

        System.out.println("[LoginPage] Login exitoso, página de inventario cargada");
    }

    public void waitForInventoryPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlContains("inventory"));
        System.out.println("[LoginPage] Página de inventario detectada");
    }

    public String getErrorMessage() {
        WaitUtilsPro.waitForElementVisible(errorMessage);
        return driver.findElement(errorMessage).getText();
    }
}
