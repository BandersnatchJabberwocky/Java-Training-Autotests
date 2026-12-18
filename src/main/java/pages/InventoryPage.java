package pages;

import io.qameta.allure.Step;
import org.helpers.Wait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

/**
 * Класс страницы каталога (инвентаря).
 */
public class InventoryPage extends BasePage {

    /**
     * Кнопка открытия меню (кэшированный).
     */
    @CacheLookup
    @FindBy(css = "[id='react-burger-menu-btn']")
    private WebElement burgerMenuButton;

    /**
     * Ссылка для выхода из аккаунта (кэшированный).
     */
    @CacheLookup
    @FindBy(css = "[id='logout_sidebar_link']")
    private WebElement logoutSidebarLink;

    /**
     * Вызов конструктора базовой страницы.
     *
     * @param driver Веб-драйвер
     */
    public InventoryPage(final WebDriver driver) {
        super(driver);
    }

    /**
     * Получить текст ссылки для выхода из аккаунта.
     *
     * @return Текст ссылки
     */
    @Step("Get logout text")
    public String getLogoutText() {
        Wait.waitUntilVisible(driver, burgerMenuButton);
        burgerMenuButton.click();
        Wait.waitUntilVisible(driver, logoutSidebarLink);
        return logoutSidebarLink.getText();
    }
}
