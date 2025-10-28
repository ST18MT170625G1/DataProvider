import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @DataProvider(name = "LoginData")
    public Object[][] getData(){
        return new Object[][]{
                {"Admin","admin123"},
                {"Admin","admin123"}
        };
    }
    @Test(dataProvider = "LoginData")
    public void login(String user, String pass) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        WebElement username = driver.findElement(By.xpath("(//input[normalize-space(@placeholder)='Username'])[1]"));
        Thread.sleep(5000);
        username.sendKeys(user);
        WebElement password =driver.findElement(By.xpath("(//input[@placeholder='Password'])[1]"));
        Thread.sleep(5000);
        password.sendKeys(pass);
        // wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(pass);
        driver.findElement(By.xpath("(//button[normalize-space()='Login'])[1]")).click();
       WebElement textt=  driver.findElement(By.xpath("(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Dashboard'])[1]"));
       System.out.println(textt.getText());
    }
    @AfterTest
    public void teardown(){
        if(driver!=null){
            driver.quit();
        }
    }
}
