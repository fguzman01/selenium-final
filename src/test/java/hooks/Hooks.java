package hooks;

import config.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    // Cambia a true si quieres modo headless
    private static final boolean HEADLESS = false;

    @Before
    public void setUp() {
        DriverFactory.initDriver(HEADLESS);
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
