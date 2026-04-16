package ru.Maria.Nau_Java.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class LoginLogoutUiTest {

    private WebDriver driver;

    private static final String BASE_URL = "http://localhost:8080";

    private static final String USERNAME = "marusya";
    private static final String PASSWORD = "123";

    @BeforeAll
    static void setupDriver() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void loginAndLogoutTest() {

        driver.get(BASE_URL + "/login");
        driver.findElement(By.name("username")).sendKeys(USERNAME);
        driver.findElement(By.name("password")).sendKeys(PASSWORD);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        String pageText = driver.getPageSource();

        assertTrue(pageText.contains("Главная страница"),
                "Не попали на главную страницу");
        assertTrue(pageText.contains("Вы успешно вошли в систему"),
                "Нет подтверждения входа");

        driver.findElement(By.cssSelector("button[type='submit']")).click();
        String afterLogout = driver.getPageSource();
        assertTrue(afterLogout.contains("Вход"),

                "Не вернулись на страницу входа");

        assertTrue(afterLogout.contains("Вы вышли из системы"),
                "Нет сообщения о выходе");
    }
}