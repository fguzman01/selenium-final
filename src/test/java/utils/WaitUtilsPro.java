package utils;

import config.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

/**
 * Clase utilitaria avanzada para manejo de esperas explícitas con control dinámico del implicitWait
 * Versión PRO con manejo robusto de excepciones, logs con colores ANSI y métodos optimizados
 */
public class WaitUtilsPro {
    
    private static final Logger logger = LoggerFactory.getLogger(WaitUtilsPro.class);
    
    // ANSI Colors para logs
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    
    // Timeout por defecto
    private static final long DEFAULT_TIMEOUT = 10;
    
    /**
     * Constructor privado para prevenir instanciación
     */
    private WaitUtilsPro() {
        throw new IllegalStateException("Utility class");
    }
    
    /**
     * Establece el implicitWait dinámicamente
     * 
     * @param seconds nuevo timeout en segundos
     * @return timeout anterior en segundos
     */
    public static long setImplicitWait(long seconds) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            // Obtener timeout actual (asumiendo que era el valor por defecto de 10s si no se había cambiado)
            long previousTimeout = 10; // Selenium no proporciona getter para implicitWait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
            logger.debug("ImplicitWait establecido a {} segundos", seconds);
            return previousTimeout;
        } catch (Exception e) {
            logger.error("Error estableciendo implicitWait: {}", e.getMessage(), e);
            return DEFAULT_TIMEOUT;
        }
    }
    
    /**
     * Restaura el implicitWait al valor anterior
     * 
     * @param previous timeout anterior en segundos
     */
    public static void restoreImplicitWait(long previous) {
        try {
            DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(previous));
            logger.debug("ImplicitWait restaurado a {} segundos", previous);
        } catch (Exception e) {
            logger.error("Error restaurando implicitWait: {}", e.getMessage(), e);
        }
    }
    
    /**
     * Log con colores ANSI
     * 
     * @param message mensaje a imprimir
     */
    private static void log(String message) {
        System.out.println(ANSI_YELLOW + "[WaitUtilsPro] " + message + ANSI_RESET);
    }
    
    /**
     * Log de éxito con color verde
     * 
     * @param message mensaje de éxito
     */
    private static void logSuccess(String message) {
        System.out.println(ANSI_GREEN + "[WaitUtilsPro] ✓ " + message + ANSI_RESET);
    }
    
    /**
     * Log de error con color rojo
     * 
     * @param message mensaje de error
     */
    private static void logError(String message) {
        System.out.println(ANSI_RED + "[WaitUtilsPro] ✗ " + message + ANSI_RESET);
    }
    
    /**
     * Espera hasta que un elemento sea visible usando timeout por defecto
     * 
     * @param locator localizador del elemento
     * @return true si el elemento es visible, false en caso contrario
     */
    public static boolean waitForElementVisible(By locator) {
        return waitForElementVisible(locator, DEFAULT_TIMEOUT);
    }
    
    /**
     * Espera hasta que un elemento sea visible
     * 
     * @param locator localizador del elemento
     * @param timeout tiempo de espera en segundos
     * @return true si el elemento es visible, false en caso contrario
     */
    public static boolean waitForElementVisible(By locator, long timeout) {
        long previousImplicitWait = 0;
        try {
            log("Esperando visibilidad del elemento: " + locator + " (timeout: " + timeout + "s)");
            logger.info("Iniciando espera para visibilidad del elemento: {}", locator);
            
            // Establecer implicitWait a 0 para evitar interferencias
            previousImplicitWait = setImplicitWait(0);
            
            WebDriver driver = DriverFactory.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            
            // Ignorar excepciones específicas
            wait.ignoring(StaleElementReferenceException.class, WebDriverException.class);
            
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            
            logSuccess("Elemento visible encontrado: " + locator);
            logger.info("Elemento visible encontrado correctamente: {}", locator);
            return element != null;
            
        } catch (Exception e) {
            logError("Error esperando visibilidad del elemento " + locator + ": " + e.getMessage());
            logger.error("Error esperando visibilidad del elemento {}: {}", locator, e.getMessage(), e);
            return false;
        } finally {
            // Restaurar implicitWait siempre
            restoreImplicitWait(previousImplicitWait);
        }
    }
    
    /**
     * Espera hasta que un elemento sea clickeable usando timeout por defecto
     * 
     * @param locator localizador del elemento
     * @return true si el elemento es clickeable, false en caso contrario
     */
    public static boolean waitForClickable(By locator) {
        return waitForClickable(locator, DEFAULT_TIMEOUT);
    }
    
    /**
     * Espera hasta que un elemento sea clickeable
     * 
     * @param locator localizador del elemento
     * @param timeout tiempo de espera en segundos
     * @return true si el elemento es clickeable, false en caso contrario
     */
    public static boolean waitForClickable(By locator, long timeout) {
        long previousImplicitWait = 0;
        try {
            log("Esperando que el elemento sea clickeable: " + locator + " (timeout: " + timeout + "s)");
            logger.info("Iniciando espera para elemento clickeable: {}", locator);
            
            // Establecer implicitWait a 0 para evitar interferencias
            previousImplicitWait = setImplicitWait(0);
            
            WebDriver driver = DriverFactory.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            
            // Ignorar excepciones específicas
            wait.ignoring(StaleElementReferenceException.class, WebDriverException.class);
            
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            
            logSuccess("Elemento clickeable encontrado: " + locator);
            logger.info("Elemento clickeable encontrado correctamente: {}", locator);
            return element != null;
            
        } catch (Exception e) {
            logError("Error esperando elemento clickeable " + locator + ": " + e.getMessage());
            logger.error("Error esperando elemento clickeable {}: {}", locator, e.getMessage(), e);
            return false;
        } finally {
            // Restaurar implicitWait siempre
            restoreImplicitWait(previousImplicitWait);
        }
    }
    
    /**
     * Limpia el texto de un elemento
     * 
     * @param locator localizador del elemento
     */
    public static void clearText(By locator) {
        long previousImplicitWait = 0;
        try {
            log("Limpiando texto del elemento: " + locator);
            logger.info("Iniciando limpieza de texto para elemento: {}", locator);
            
            // Establecer implicitWait a 0 para evitar interferencias
            previousImplicitWait = setImplicitWait(0);
            
            WebDriver driver = DriverFactory.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            
            // Ignorar excepciones específicas
            wait.ignoring(StaleElementReferenceException.class, WebDriverException.class);
            
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.clear();
            
            logSuccess("Texto limpiado del elemento: " + locator);
            logger.info("Texto limpiado correctamente del elemento: {}", locator);
            
        } catch (Exception e) {
            logError("Error limpiando texto del elemento " + locator + ": " + e.getMessage());
            logger.error("Error limpiando texto del elemento {}: {}", locator, e.getMessage(), e);
            throw new RuntimeException("Falló al limpiar texto del elemento: " + locator, e);
        } finally {
            // Restaurar implicitWait siempre
            restoreImplicitWait(previousImplicitWait);
        }
    }
    
    /**
     * Espera hasta que un elemento contenga un texto específico
     * 
     * @param locator localizador del elemento
     * @param text texto esperado
     * @param timeout tiempo de espera en segundos
     * @return true si el texto está presente, false en caso contrario
     */
    public static boolean waitForTextPresent(By locator, String text, long timeout) {
        long previousImplicitWait = 0;
        try {
            log("Esperando texto '" + text + "' en elemento: " + locator + " (timeout: " + timeout + "s)");
            logger.info("Iniciando espera para texto '{}' en elemento: {}", text, locator);
            
            // Establecer implicitWait a 0 para evitar interferencias
            previousImplicitWait = setImplicitWait(0);
            
            WebDriver driver = DriverFactory.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            
            // Ignorar excepciones específicas
            wait.ignoring(StaleElementReferenceException.class, WebDriverException.class);
            
            boolean textPresent = wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
            
            logSuccess("Texto '" + text + "' encontrado en elemento: " + locator);
            logger.info("Texto '{}' encontrado correctamente en elemento: {}", text, locator);
            return textPresent;
            
        } catch (Exception e) {
            logError("Error esperando texto '" + text + "' en elemento " + locator + ": " + e.getMessage());
            logger.error("Error esperando texto '{}' en elemento {}: {}", text, locator, e.getMessage(), e);
            return false;
        } finally {
            // Restaurar implicitWait siempre
            restoreImplicitWait(previousImplicitWait);
        }
    }
}