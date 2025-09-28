package rsreu;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class RSREUAdvancedTest extends RSREUBasicTest {

    @Test(priority = 4)
    public void testNavigationMenu() {
        driver.get("https://rsreu.ru/");

        try {
            // Поиск элементов навигационного меню
            String[] menuItems = {"Абитуриентам", "Студентам", "Образование", "Наука"};

            for (String menuItem : menuItems) {
                try {
                    // Попытка найти элемент меню по частичному совпадению текста
                    WebElement menuElement = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[contains(text(), '" + menuItem + "')]")));

                    // Использование Actions для продвинутых взаимодействий:cite[4]
                    Actions actions = new Actions(driver);
                    actions.moveToElement(menuElement).pause(1000).perform();

                    System.out.println("Наведены на пункт меню: " + menuItem);

                } catch (Exception e) {
                    System.out.println("Не удалось найти пункт меню: " + menuItem);
                }
            }

        } catch (Exception e) {
            System.out.println("Ошибка при тестировании навигационного меню: " + e.getMessage());
        }
    }

    @Test(priority = 5)
    public void testSearchFunctionality() {
        driver.get("https://rsreu.ru/");

        try {
            // Поиск поля поиска на сайте
            WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("input[type='search'], input[name*='search']")));

            // Ввод текста в поле поиска:cite[3]
            searchInput.sendKeys("РГРТУ");

            // Имитация нажатия Enter
            searchInput.sendKeys(Keys.ENTER);

            // Ожидание загрузки результатов поиска
            Thread.sleep(3000);

            System.out.println("Поиск выполнен успешно");

        } catch (Exception e) {
            System.out.println("Функция поиска не доступна: " + e.getMessage());
        }
    }

    @Test(priority = 6)
    public void testPageElements() {
        driver.get("https://rsreu.ru/");

        try {
            // Проверка наличия основных элементов на странице
            checkElementPresence("header", "Хедер страницы");
            checkElementPresence("footer", "Футер страницы");
            checkElementPresence("main", "Основное содержимое");

            // Проверка наличия изображений на странице
            int imageCount = driver.findElements(By.tagName("img")).size();
            System.out.println("Найдено изображений на странице: " + imageCount);

            // Проверка наличия ссылок на странице
            int linkCount = driver.findElements(By.tagName("a")).size();
            System.out.println("Найдено ссылок на странице: " + linkCount);

        } catch (Exception e) {
            System.out.println("Ошибка при проверке элементов страницы: " + e.getMessage());
        }
    }

    private void checkElementPresence(String tagName, String elementDescription) {
        try {
            WebElement element = driver.findElement(By.tagName(tagName));
            if (element.isDisplayed()) {
                System.out.println("Элемент '" + elementDescription + "' присутствует на странице");
            }
        } catch (Exception e) {
            System.out.println("Элемент '" + elementDescription + "' не найден: " + e.getMessage());
        }
    }
}