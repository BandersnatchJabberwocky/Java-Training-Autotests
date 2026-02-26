package pages;

import org.helpers.Wait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Класс страницы входа saucedemo.com
 */
public class LoginPage extends BasePage {

    /**
     * Поле ввода имени пользователя (xpath, точное соответствие)
     */
    @FindBy(xpath = "//*[@id='user-name']")
    WebElement usernameInput;

    /**
     * Поле ввода пароля (xpath, частичное совпадение)
     */
    @FindBy(xpath = "//*[contains(@type, 'password')]")
    WebElement passwordInput;

    /**
     * Кнопка входа (css, частичное совпадение)
     */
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
        Wait.waitUntilVisible(driver, usernameInput);
        usernameInput.sendKeys(username);
        return this;
    }

    /**
     * Ввести строку в поле ввода пароля (императивный).
     * @param password Строка с паролем
     * @return Текущая страница
     */
    public LoginPage inputPassword(String password) {
        Wait.waitUntilVisible(driver, passwordInput);
        passwordInput.sendKeys(password);
        return this;
    }

    /**
     * Нажать кнопку входа (императивный).
     * @return Страница каталога
     */
    public InventoryPage submitLogin() {
        Wait.waitUntilVisible(driver, loginButton);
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
        Wait.waitUntilVisible(driver, usernameInput);
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
        return new InventoryPage(driver);
    }
}
