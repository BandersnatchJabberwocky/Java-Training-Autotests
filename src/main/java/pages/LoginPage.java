package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

/**
 * Класс страницы входа saucedemo.com
 */
public class LoginPage extends BasePage {

    /**
     * Поле ввода имени пользователя (xpath, точное соответствие, кэшированный)
     */
    @CacheLookup
    @FindBy(xpath = "//*[@id='user-name']")
    WebElement usernameInput;

    /**
     * Поле ввода пароля (xpath, частичное совпадение, кэшированный)
     */
    @CacheLookup
    @FindBy(xpath = "//*[contains(@type, 'password')]")
    WebElement passwordInput;

    /**
     * Кнопка входа (css, частичное совпадение, кэшированный)
     */
    @CacheLookup
    @FindBy(css = "[type~='submit']")
    WebElement loginButton;

    /**
     * Вызов конструктора базовой страницы.
     * @param driver Веб-драйвер
     */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Ввести строку в поле ввода имени пользователя (императивный).
     * @param username Строка с именем пользователя
     * @return Текущая страница
     */
    public LoginPage inputUsername(String username) {
        usernameInput.sendKeys(username);
        return this;
    }

    /**
     * Ввести строку в поле ввода пароля (императивный).
     * @param password Строка с паролем
     * @return Текущая страница
     */
    public LoginPage inputPassword(String password) {
        passwordInput.sendKeys(password);
        return this;
    }

    /**
     * Нажать кнопку входа (императивный).
     * @return Страница каталога
     */
    public InventoryPage submitLogin() {
        loginButton.click();
        return new InventoryPage(driver);
    }

    /**
     * Произвести вход (декларативный).
     * @param username Имя пользователя
     * @param password Пароль
     * @return Страница каталога
     */
    public InventoryPage performLogin(String username, String password) {
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
        return new InventoryPage(driver);
    }
}
