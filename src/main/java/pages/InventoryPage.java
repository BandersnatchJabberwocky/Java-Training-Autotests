package pages;

import org.helpers.Wait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Класс страницы каталога (инвентаря)
 */
public class InventoryPage extends BasePage {

    /**
     * Кнопка открытия меню
     */
    @FindBy(css = "[id='react-burger-menu-btn']")
    WebElement burgerMenuButton;

    /**
     * Ссылка для выхода из аккаунта
     */
    @FindBy(css = "[id='logout_sidebar_link']")
    WebElement logoutSidebarLink;

    /**
     * Вызов конструктора базовой страницы.
     * @param driver Веб-драйвер
     */
    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Получить текст ссылки для выхода из аккаунта
     * @return текст ссылки
     */
    public String getLogoutText() {
        Wait.waitUntilVisible(driver, burgerMenuButton);
        burgerMenuButton.click();
        Wait.waitUntilVisible(driver, logoutSidebarLink);
        return logoutSidebarLink.getText();
    }

}
