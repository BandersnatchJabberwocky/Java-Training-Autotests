import org.helpers.PropertyProvider;
import org.helpers.YandexRequests;
import org.testng.annotations.Test;

/**
 * Класс для тестов авторизации Yandex Disc API.
 */
public final class YandexAPIAuthTests extends BaseAPITest {

    @Test(description = "YandexAPI correct auth test", priority = 1)
    public void authCorrectTest() {
        YandexRequests.authYD(
                PropertyProvider.getSecretsInstance().getProperty("yd.login"),
                PropertyProvider.getSecretsInstance().getProperty("yd.display.name"));
    }

    @Test(description = "YandexAPI incorrect auth test", priority = 2)
    public void authIncorrectTest() {
        YandexRequests.authYD();
    }
}
