package pages;

import io.qameta.allure.Step;
import org.helpers.Wait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Класс страницы входа saucedemo.com.
 */
public class LoginPage extends BasePage {

    /**
     * Поле ввода имени пользователя (xpath, точное совпадение).
     */
    @FindBy(xpath = "//*[@id='user-name']")
    private WebElement usernameInput;

    /**
     * Поле ввода пароля (xpath, частичное совпадение).
     */
    @FindBy(xpath = "//*[contains(@type, 'password')]")
    private WebElement passwordInput;

    /**
     * Кнопка входа (css, частичное совпадение).
     */
    @FindBy(css = "[type~='submit']")
    private WebElement loginButton;

    /**
     * Контейнер сообщения об ошибке (css, точное совпадение).
     */
    @FindBy(css = "[data-test='error']")
    private WebElement errorMessageContainer;

    /**
     * Вызов конструктора базовой страницы.
     *
     * @param driver Веб-драйвер
     */
    public LoginPage(final WebDriver driver) {
        super(driver);
    }

    /**
     * Ввести строку в поле ввода имени пользователя (императивный).
     *
     * @param username Строка с именем пользователя
     * @return Текущая страница
     */
    @Step("Input username in form in form (imperative)")
    public LoginPage inputUsername(final String username) {
        Wait.waitUntilVisible(driver, usernameInput);
        usernameInput.sendKeys(username);
        return this;
    }

    /**
     * Ввести строку в поле ввода пароля (императивный).
     *
     * @param password Строка с паролем
     * @return Текущая страница
     */
    @Step("Input password in form (imperative)")
    public LoginPage inputPassword(final String password) {
        Wait.waitUntilVisible(driver, passwordInput);
        passwordInput.sendKeys(password);
        return this;
    }

    /**
     * Нажать кнопку входа (императивный).
     *
     * @return Страница каталога
     */
    @Step("Submit login button (imperative)")
    public InventoryPage submitLogin() {
        Wait.waitUntilVisible(driver, loginButton);
        loginButton.click();
        return new InventoryPage(driver);
    }

    /**
     * Произвести вход (декларативный).
     *
     * @param username Имя пользователя
     * @param password Пароль
     * @return Страница каталога
     */
    @Step("Perform login (declarative)")
    public InventoryPage performLogin(final String username,
                                      final String password) {
        Wait.waitUntilVisible(driver, usernameInput);
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
        return new InventoryPage(driver);
    }

    /**
     * Получить сообщение об ошибке.
     *
     * @return Сообщение об ошибке
     */
    @Step("Get error message")
    public String getErrorMessage() {
        Wait.waitUntilVisible(driver, errorMessageContainer);
        return errorMessageContainer.getText();
    }
}
