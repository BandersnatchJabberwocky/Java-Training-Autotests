import org.helpers.PropertyProvider;
import org.helpers.YandexRequests;
import org.junit.jupiter.api.BeforeAll;

/**
 * Базовый класс для тестов Yandex Disc API.
 */
public class BaseAPITest {

    /**
     * Инициализация спецификации запросов перед тестами.
     */
    @BeforeAll
    public static void initSpec() {
        YandexRequests.initRequestSpecification(
                PropertyProvider.getSecretsInstance().getProperty("oauth.token"),
                PropertyProvider.getEnvLocalInstance().getProperty("base.api.url"));
    }
}
