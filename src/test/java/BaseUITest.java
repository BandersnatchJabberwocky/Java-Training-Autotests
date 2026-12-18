import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/*
Для тестовых классов необходимо создавать базовый класс от которого они будут наследоваться,
это нужно для указания общих для всех классов типовых действий с помощью аннотаций @Before* @After*
Для каждого уровня: группа, сьют, тест, класс, метод существуют аннотации @Before* @After*

@Before* @After* методы не должны быть с private доступом для их работы (В junit необязательно)
 */
/**
 * Базовый класс для UI тестов.
 */
public class BaseUITest {
    /**
     * Веб-драйвер.
     */
    static WebDriver driver;

    /**
     * Инициализация перед тестовым классом.
     */
    @BeforeAll  // В junit нет прямого эквивалента @Before/AfterTest
    public static void init() {    // В junit нет интерфейса ITestContext
        FirefoxOptions ffOptions = new FirefoxOptions();
        ffOptions.addArguments("--headless=new");    // Headless-режим
        driver = new FirefoxDriver(ffOptions);
        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(10));
    }

    /**
     * Выйти из драйвера после теста.
     */
    @AfterAll   // @Before/AfterTest выполняется до/после выполнения тестового класса
    public static void tearDown() {     // Метод помеченный @Before/AfterTest должен быть статическим
        driver.quit();
    }
}
