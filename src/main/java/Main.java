//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedCondition;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import java.time.Duration;
//import java.util.concurrent.TimeUnit;

/*
public class Main {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();

        driver.get("https://google.com");
        WebElement accept = driver.findElement(By.xpath("//*[@id=\"L2AGLb\"]/div"));
        accept.click();

        WebElement input = driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
        WebElement inputs = driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
        input.click();
        driver.quit();


    }
}
*/

//public class Main {
//    public static void main(String[] args){
//        WebDriver driver = new ChromeDriver();
//
//        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); // неявное ожидание
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // неявное ожидание
//
//        WebElement element = (new WebDriverWait(driver, Duration.ofSeconds(10))
//                .until(ExpectedConditions.presenceOfElementLocated(By.id("123"))));
//
//
//        // используем явное ожидание когда ждем пока элемент пропадет,
//        // иначе это сделать нельзя, только через явные ожидания
//    }
//}

//public class Main {
//    public static void main(String[] args){
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.avito.ru/");
//        WebElement xyita = driver.findElement(By.cssSelector("[data-marker*='onboarding']"));
//        xyita.click();
//
//
//        WebElement element = driver.findElement(By.xpath("//span[contains(text(),'категории')]"));
//
//
//
//
//        String param = element.getAttribute("offsetHeight");
//        System.out.println(param);
//        driver.close();
//        // используем явное ожидание когда ждем пока элемент пропадет,
//        // иначе это сделать нельзя, только через явные ожидания
//    }
//}


