import org.helpers.PropertyProvider;
import org.helpers.YandexRequests;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Класс для тестов авторизации Yandex Disc API.
 */
public final class YandexAPIAuthTests extends BaseAPITest {

    @Test
    @DisplayName("YandexAPI correct auth test")
    public void authCorrectTest() {
        YandexRequests.authYD(
                PropertyProvider.getSecretsInstance().getProperty("yd.login"),
                PropertyProvider.getSecretsInstance().getProperty("yd.display.name"));
    }

    @Test
    @DisplayName("YandexAPI incorrect auth test")
    public void authIncorrectTest() {
        YandexRequests.authYD();
    }
}
