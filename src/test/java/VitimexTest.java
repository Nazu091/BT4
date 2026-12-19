import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VitimexTest {
    private WebDriver driver;

    @BeforeEach
    void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void ThaoTac() throws InterruptedException{
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("http://vitimex.com.vn/");
        Thread.sleep(3000);

        WebElement danhMuc = driver.findElement(By.xpath("//*[@id=\"nav-menu\"]/ul/li[2]/a/span"));
        js.executeScript("arguments[0].click()",danhMuc);
        Thread.sleep(3000);

        WebElement danhMu = driver.findElement(By.xpath("//*[@id=\"collection-page\"]/div[1]/div[7]/div/div/div/div[1]/div/div[1]/div/div[1]/a"));
        js.executeScript("arguments[0].click()",danhMu);
        Thread.sleep(3000);

        WebElement danhM = driver.findElement(By.xpath("//*[@id=\"variant-swatch-2\"]/div[2]/div[1]/label"));
        js.executeScript("arguments[0].click()",danhM);
        Thread.sleep(500);

        WebElement danh = driver.findElement(By.xpath("//*[@id=\"productdetail-page\"]/div[2]/div[1]/div/div/div[2]/div[2]/div[5]/div[1]/div/button[2]"));
        js.executeScript("arguments[0].click()",danh);
        Thread.sleep(500);

        WebElement dan = driver.findElement(By.xpath("//*[@id=\"btn-addtocart\"]/span"));
        js.executeScript("arguments[0].click()",dan);
        Thread.sleep(50000);
    }

    @AfterEach
    void quit(){
        driver.quit();
    }
}
