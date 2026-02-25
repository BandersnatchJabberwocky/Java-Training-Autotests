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
public class SaucedemoTests extends BaseUITest {
    /**
     * Страница входа
     */
    LoginPage loginPage;

    @DataProvider(name = "Usernames")
    public Object[] dpMethod() {
        return new Object[] {
                "standard_user",
                "locked_out_user",
                "problem_user",
                "performance_glitch_user",
                "error_user",
                "visual_user"
        };
    }

    /**
     * Инициализировать страницу входа перед тестовыми методами
     */
    @BeforeMethod
    public final void setup() {
        driver.get(PropertyProvider.getInstance().getProperty("base.ui.url"));
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Тест аутентификации (императивный, использует data provider)", dataProvider = "Usernames")
    public void AuthImpTest(String username) {
        InventoryPage inventoryPage = loginPage.inputUsername(username)
                .inputPassword("secret_sauce")
                .submitLogin();
        // Декларативная часть
        Assert.assertEquals(inventoryPage.getLogoutText(), "Logout", "Аутентификация пошла не по плану");
    }

    @Test(description = "Тест аутентификации (декларативный, использует секреты)", priority = 1)
    public void AuthDecTest() {
        PropertyProvider secretsProvider = new PropertyProvider("secrets.properties");
        InventoryPage inventoryPage = loginPage.performLogin(secretsProvider.getProperty("sauce.username"),
                        secretsProvider.getProperty("sauce.password"));

        Assert.assertEquals(inventoryPage.getLogoutText(), "Logout", "Аутентификация пошла не по плану");
    }

    /**
     * Очистить все куки после тестового метода
     */
    @AfterMethod
    public final void clearCookies() {
        driver.manage().deleteAllCookies();
    }
}
