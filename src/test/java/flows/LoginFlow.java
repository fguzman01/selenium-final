package flows;

import config.DriverFactory;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class LoginFlow {

    private final WebDriver driver;
    private final LoginPage loginPage;

    public LoginFlow() {
        this.driver = DriverFactory.getDriver();
        this.loginPage = new LoginPage();
    }

    public void openOnly() {
        loginPage.open();
    }

    /**
     * Flujo completo de login con usuario estándar
     */
    public void loginWithValidUser() throws InterruptedException {
        loginPage.open();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        loginPage.waitForInventoryPage();
    }

    /**
     * Login con credenciales vacias
     * @throws InterruptedException
     */

    public void loginEmpty() throws InterruptedException {
        loginPage.open();
        Thread.sleep(1000); // small delay to simulate user pause
        loginPage.clickLogin(); // No username / password
    }

    /**
     * Mensaje de error credenciales vacias
     * @return
     */

    public String getErrorMessage() {

        return loginPage.getErrorMessage();
    }

    /**
     * Devuelve la URL actual del navegador
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
