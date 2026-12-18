package org.helpers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Класс явных ожиданий.
 */
public final class Wait {
    private Wait() {
    }

    /**
     * Ожидание видимости веб-элемента (3 секунды).
     *
     * @param driver  текущий веб-драйвер
     * @param element веб-элемент
     */
    public static void waitUntilVisible(final WebDriver driver,
                                        final WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(element));
    }
}
