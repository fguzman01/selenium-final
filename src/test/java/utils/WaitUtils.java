package utils;

import config.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

/**
 * Clase utilitaria para manejo de esperas explícitas con WebDriverWait
 * Proporciona métodos estáticos para diferentes tipos de esperas comunes
 */
public class WaitUtils {
    
    private static final Logger logger = LoggerFactory.getLogger(WaitUtils.class);
    
    /**
     * Constructor privado para prevenir instanciación
     */
    private WaitUtils() {
        throw new IllegalStateException("Utility class");
    }
    
    /**
     * Espera hasta que un elemento sea visible en la página
     * 
     * @param element elemento web a esperar
     * @param timeout tiempo de espera en segundos
     * @return WebElement una vez que es visible
     * @throws RuntimeException si el elemento no se vuelve visible en el tiempo especificado
     */
    public static WebElement waitForVisibility(WebElement element, long timeout) {
        try {
            logger.debug("Esperando visibilidad del elemento con timeout: {} segundos", timeout);
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeout));
            WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(element));
            logger.debug("Elemento visible encontrado correctamente");
            return visibleElement;
        } catch (Exception e) {
            logger.error("Error esperando visibilidad del elemento después de {} segundos: {}", timeout, e.getMessage());
            throw new RuntimeException("El elemento no se volvió visible en " + timeout + " segundos", e);
        }
    }
    
    /**
     * Espera hasta que un elemento sea clickeable
     * 
     * @param element elemento web a esperar
     * @param timeout tiempo de espera en segundos
     * @return WebElement una vez que es clickeable
     * @throws RuntimeException si el elemento no se vuelve clickeable en el tiempo especificado
     */
    public static WebElement waitForClickable(WebElement element, long timeout) {
        try {
            logger.debug("Esperando que el elemento sea clickeable con timeout: {} segundos", timeout);
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeout));
            WebElement clickableElement = wait.until(ExpectedConditions.elementToBeClickable(element));
            logger.debug("Elemento clickeable encontrado correctamente");
            return clickableElement;
        } catch (Exception e) {
            logger.error("Error esperando que el elemento sea clickeable después de {} segundos: {}", timeout, e.getMessage());
            throw new RuntimeException("El elemento no se volvió clickeable en " + timeout + " segundos", e);
        }
    }
    
    /**
     * Espera hasta que un elemento contenga un texto específico
     * 
     * @param element elemento web a verificar
     * @param text texto esperado
     * @param timeout tiempo de espera en segundos
     * @return boolean true si el texto está presente
     * @throws RuntimeException si el texto no aparece en el tiempo especificado
     */
    public static boolean waitForTextToBePresent(WebElement element, String text, long timeout) {
        try {
            logger.debug("Esperando que el elemento contenga el texto '{}' con timeout: {} segundos", text, timeout);
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeout));
            boolean textPresent = wait.until(ExpectedConditions.textToBePresentInElement(element, text));
            logger.debug("Texto '{}' encontrado en el elemento correctamente", text);
            return textPresent;
        } catch (Exception e) {
            logger.error("Error esperando el texto '{}' después de {} segundos: {}", text, timeout, e.getMessage());
            throw new RuntimeException("El texto '" + text + "' no apareció en " + timeout + " segundos", e);
        }
    }
    
    /**
     * Espera hasta que un elemento sea visible con timeout por defecto de 10 segundos
     * 
     * @param element elemento web a esperar
     * @return WebElement una vez que es visible
     */
    public static WebElement waitForVisibility(WebElement element) {
        return waitForVisibility(element, 10);
    }
    
    /**
     * Espera hasta que un elemento sea clickeable con timeout por defecto de 10 segundos
     * 
     * @param element elemento web a esperar
     * @return WebElement una vez que es clickeable
     */
    public static WebElement waitForClickable(WebElement element) {
        return waitForClickable(element, 10);
    }
    
    /**
     * Espera hasta que un elemento contenga un texto específico con timeout por defecto de 10 segundos
     * 
     * @param element elemento web a verificar
     * @param text texto esperado
     * @return boolean true si el texto está presente
     */
    public static boolean waitForTextToBePresent(WebElement element, String text) {
        return waitForTextToBePresent(element, text, 10);
    }
}