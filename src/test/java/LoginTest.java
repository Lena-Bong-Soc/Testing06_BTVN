import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {
    WebDriver driver;
    WebDriverWait wait;
    private final static String BASE_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private final static String USERNAME = "Admin";
    private final static String PASSWORD = "admin123";
    private final static String ERROR_MESSAGE = "Invalid credentials";



    @BeforeTest
    public void setUp() {
        //Tao chromedriver
        WebDriverManager.chromedriver().setup();

        //Option de tuy chinh version cua driver
        //driver = new ChromeDriver(); //Cach 2 ngan gon
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Mo to man hinh
        driver.manage().window().maximize();

    }

//Priority: Define thu tu uu tien cua tcs
    @Test(priority = 1)
    public void loginSucessfully() throws InterruptedException {
        driver.get(BASE_URL);
        Thread.sleep(3000);
        //Kiem tra da vao trang dashboard chua

        //Fill username va password
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys(USERNAME);
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys(PASSWORD);
        //Click login button
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        loginBtn.click();
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),"Login Fail");



    }
    @Test(priority = 2)
    public void loginFail() throws InterruptedException {
        driver.get(BASE_URL);
        Thread.sleep(3000);
        //Kiem tra da vao trang dashboard chua

        //Fill username va password
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys("1234");
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys(PASSWORD);
        //Click login button
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        loginBtn.click();
        Thread.sleep(3000);
       // Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),"Login Fail");
        WebElement errorMessage = driver.findElement(By.xpath("//p[text()='Invalid credentials']"));
        System.out.println(errorMessage.getText());
        Assert.assertEquals(errorMessage.getText(),ERROR_MESSAGE);
       // Assert.assertEquals(driver.getCurrentUrl(),BASE_URL);



    }
    @AfterTest
    public void tearDown() {
        //Xoa du lieu moi chay xong de khong ton bo nho
        //close the browser
        //neu driver van con trong bo nho => clear
        if (driver != null) {
           driver.quit();
        }
}}
