package rsreu;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;

public class RSREUBasicTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor jsExecutor;

    @BeforeTest
    public void setUp() {
        // WebDriverManager автоматически управляет драйверами браузера:cite[5]
        WebDriverManager.chromedriver().setup();

        // Инициализация экземпляра ChromeDriver:cite[1]
        driver = new ChromeDriver();

        // Инициализация явного ожидания (10 секунд):cite[3]
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Инициализация исполнителя JavaScript для расширенных операций
        jsExecutor = (JavascriptExecutor) driver;

        // Максимизация окна браузера
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void testHomePageNavigation() {
        // Открытие главной страницы сайта РГРТУ:cite[3]
        driver.get("https://rsreu.ru/");

        // Получение и вывод заголовка страницы:cite[3]
        String pageTitle = driver.getTitle();
        System.out.println("Заголовок страницы: " + pageTitle);

        // Проверка, что заголовок не пустой
        assert !pageTitle.isEmpty() : "Заголовок страницы не должен быть пустым";

        // Получение и вывод текущего URL
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Текущий URL: " + currentUrl);
    }

    @Test(priority = 2)
    public void testPageInteraction() {
        // Повторная навигация на случай, если тесты запускаются отдельно
        driver.get("https://rsreu.ru/");

        try {
            // Поиск и клик по логотипу (пример поиска по CSS-селектору)
            WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.logo, a[href*='/']")));
            logo.click();
            System.out.println("Успешно кликнули по логотипу");

            // Небольшая пауза для загрузки страницы
            Thread.sleep(2000);

        } catch (Exception e) {
            System.out.println("Не удалось найти логотип: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void testAdvancedSeleniumFeatures() {
        driver.get("https://rsreu.ru/");

        try {
            // Создание скриншота страницы:cite[4]
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(screenshot.toPath(), new File("rsreu_homepage.png").toPath());
            System.out.println("Скриншот сохранен как 'rsreu_homepage.png'");

            // Выполнение JavaScript для прокрутки страницы вниз:cite[4]
            jsExecutor.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            System.out.println("Выполнена прокрутка до нижней части страницы");

            // Пауза для визуализации прокрутки
            Thread.sleep(2000);

            // Выполнение JavaScript для прокрутки страницы вверх
            jsExecutor.executeScript("window.scrollTo(0, 0)");
            System.out.println("Выполнена прокрутка до верхней части страницы");

        } catch (Exception e) {
            System.out.println("Ошибка при выполнении расширенных операций: " + e.getMessage());
        }
    }

    @AfterTest
    public void tearDown() {
        // Закрытие браузера после выполнения всех тестов:cite[3]
        if (driver != null) {
            driver.quit();
            System.out.println("Браузер успешно закрыт");
        }
    }
}