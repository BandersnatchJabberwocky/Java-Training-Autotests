package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Базовый класс для тестов.
 */
public class BasePage {
    /**
     * Веб-драйвер.
     */
    protected final WebDriver driver;

    /**
     * Инициализация элементов с помощью PageFactory.
     *
     * @param webDriver Веб-драйвер
     */
    public BasePage(final WebDriver webDriver) {
        try {
            PageFactory.initElements(webDriver, this);
            this.driver = webDriver;
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }
}
