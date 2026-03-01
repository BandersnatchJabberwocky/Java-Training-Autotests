import org.helpers.PropertyProvider;
import org.helpers.YandexRequests;
import org.testng.annotations.BeforeTest;

/**
 * Базовый класс для тестов Yandex Disc API.
 */
public class BaseAPITest {

    /**
     * Инициализация спецификации запросов перед тестами.
     */
    @BeforeTest
    public void initSpec() {
        YandexRequests.initRequestSpecification(
                PropertyProvider.getSecretsInstance().getProperty("oauth.token"),
                PropertyProvider.getEnvLocalInstance().getProperty("base.api.url"));
    }
}
