import org.helpers.PropertyProvider;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.InventoryPage;
import pages.LoginPage;

/**
 * Класс тестов для saucedemo.com
 */
public class SaucedemoUITests extends BaseUITest {
    /**
     * Страница входа
     */
    LoginPage loginPage;

    /**
     * Инициализировать страницу входа перед тестовыми методами (@BeroreEach выполняется перед каждым отдельным тестовым методом)
     */
    @BeforeEach
    public final void setup() {
        driver.get(PropertyProvider.getEnvLocalInstance().getProperty("base.ui.url"));
        loginPage = new LoginPage(driver);
    }

    @ParameterizedTest()
    @DisplayName("Императивный тест аутентификации (использует @ParameterizedTest с @ValueSource)")
    @ValueSource(strings = {
            "standard_user",
            "problem_user",
            "performance_glitch_user",
            "error_user",
            "visual_user"
    })
    public void ImperativeAuthTest(String username) {
        InventoryPage inventoryPage = loginPage
                .inputUsername(username)
                .inputPassword("secret_sauce")
                .submitLogin(); // Императивный тест, т.е. описывает КАК совершить действие

        Assertions.assertEquals(
                "Logout",
                inventoryPage.getLogoutText(),
                "Аутентификация не прошла");
    }

    @Test
    @DisplayName("Декларативный тест аутентификации (использует секреты)")
    public void DeclarativeAuthTest() {
        InventoryPage inventoryPage = loginPage.performLogin(   // Декларативный тест, т.е. описывает ЧТО надо сделать
                PropertyProvider.getSecretsInstance().getProperty("sauce.username"),
                PropertyProvider.getSecretsInstance().getProperty("sauce.password")
        );

        Assertions.assertEquals(
                "Logout",
                inventoryPage.getLogoutText(),
                "Аутентификация не прошла");
    }

    @Test
    @DisplayName("Негативный тест аутентификации (декларативный)")
    public void NegativeAuthTest() {
        loginPage.performLogin(
                "locked_out_user",
                "secret_sauce"
        );

        Assertions.assertEquals(
                "Epic sadface: Sorry, this user has been locked out.",
                loginPage.getErrorMessage(),
                "Заблокированный пользователь прошёл аутентификацию");
        // Негативный тест, т.е. проверяет некорректный сценарий (аутентификация заблокированного пользователя является негативным сценарием с точки зрения бизнес-правил)
    }

    /**
     * Очистить все куки после тестового метода (@AfterEach выполняется после каждого отдельного тестового метода)
     */
    @AfterEach
    public final void clearCookies() {
        driver.manage().deleteAllCookies();
    }
}
