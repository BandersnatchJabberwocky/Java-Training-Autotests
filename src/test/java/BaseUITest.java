import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestContext;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

/*
Для тестовых классов необходимо создавать базовый класс от которого они будут наследоваться,
это нужно для указания общих для всех классов типовых действий с помощью аннотаций @Before* @After*
Для каждого уровня: группа, сьют, тест, класс, метод существуют аннотации @Before* @After*

@Before* @After* методы не должны быть с private доступом для их работы
 */
/**
 * Базовый класс для UI тестов.
 */
public class BaseUITest {
    /**
     * Веб-драйвер.
     */
    WebDriver driver;

    /**
     * Инициализация перед тестовым классом.
     * @param context Контекст теста
     */
    @BeforeClass
    public final void init(final ITestContext context) {
        FirefoxOptions ffOptions = new FirefoxOptions();
        driver = new FirefoxDriver(ffOptions);
        int wait = 5;
        driver.manage().window().maximize();
        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(wait));
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(wait));
        context.setAttribute("driver", driver);
    }

    /**
     * Выйти из драйвера после теста.
     */
    @AfterTest
    public void tearDown() { driver.quit();}
}
