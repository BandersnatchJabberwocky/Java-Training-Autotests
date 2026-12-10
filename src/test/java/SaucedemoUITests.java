import org.helpers.PropertyProvider;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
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

    @DataProvider(name = "Usernames")
    public Object[] dpMethod() {
        return new Object[] {
                "standard_user",
                "problem_user",
                "performance_glitch_user",
                "error_user",
                "visual_user"
        };
    }

    /**
     * Инициализировать страницу входа перед тестовыми методами (@BeroreMethod выполняется перед каждым отдельным тестовым методом)
     */
    @BeforeMethod
    public final void setup() {
        driver.get(PropertyProvider.getEnvLocalInstance().getProperty("base.ui.url"));
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Императивный тест аутентификации (использует data provider)", dataProvider = "Usernames")
    public void ImperativeAuthTest(String username) {
        InventoryPage inventoryPage = loginPage
                .inputUsername(username)
                .inputPassword("secret_sauce")
                .submitLogin(); // Императивный тест, т.е. описывает КАК совершить действие

        Assert.assertEquals(
                inventoryPage.getLogoutText(),
                "Logout",
                "Аутентификация не прошла");
    }

    @Test(description = "Декларативный тест аутентификации (использует секреты)", priority = 1)
    public void DeclarativeAuthTest() {
        InventoryPage inventoryPage = loginPage.performLogin(   // Декларативный тест, т.е. описывает ЧТО надо сделать
                PropertyProvider.getSecretsInstance().getProperty("sauce.username"),
                PropertyProvider.getSecretsInstance().getProperty("sauce.password")
        );

        Assert.assertEquals(
                inventoryPage.getLogoutText(),
                "Logout",
                "Аутентификация не прошла");
    }

    @Test(description = "Негативный тест аутентификации (декларативный)")
    public void NegativeAuthTest() {
        loginPage.performLogin(
                "locked_out_user",
                "secret_sauce"
        );

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.",
                "Заблокированный пользователь прошёл аутентификацию");
        // Негативный тест, т.е. проверяет некорректный сценарий (аутентификация заблокированного пользователя является негативным сценарием с точки зрения бизнес-правил)
    }

    /**
     * Очистить все куки после тестового метода (@AfterMethod выполняется после каждого отдельного тестового метода)
     */
    @AfterMethod
    public final void clearCookies() {
        driver.manage().deleteAllCookies();
    }
}
