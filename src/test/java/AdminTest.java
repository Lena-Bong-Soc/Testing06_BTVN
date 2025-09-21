import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AdminTest {
    WebDriver driver;
    WebDriverWait wait;
    private final static String BASE_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private final static String USERNAME = "Admin";
    private final static String PASSWORD = "admin123";
    //Locator Login page
    private final static By USERNAME_LCT = By.name("username");
    private final static By PASSWORD_LCT = By.name("password");
    private final static By LOGIN_BTN_LCT = By.xpath("//button[@type='submit']");

    //Locator Dashboard page
    private final static By ADMIN_LCT = By.xpath("//span[text()='Admin']");
    private final static By PIM_LCT = By.xpath("//span[text()='PIM']");
    private final static By LEAVE_LCT = By.xpath("//span[text()='Leave']");

    @BeforeTest()
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        Thread.sleep(5000);

        WebElement username = driver.findElement(USERNAME_LCT);
        username.sendKeys(USERNAME);
        WebElement password = driver.findElement(PASSWORD_LCT);
        password.sendKeys(PASSWORD);
        //Click login button
        WebElement loginBtn = driver.findElement(LOGIN_BTN_LCT);
        loginBtn.click();
        Thread.sleep(5000);
        WebElement menu = driver.findElement(By.xpath("//span[text()='Admin']"));
        menu.click();
        Thread.sleep(2000);


    }
    @Test
    public void titleAdminDisplay() throws InterruptedException{
        WebElement adminTitle = driver.findElement(By.xpath("//h6[text()='Admin']"));
        System.out.println("In ra title: "+ adminTitle.getText());
        Assert.assertTrue(adminTitle.isDisplayed(), "Tieu de khong hien thi");
    }
    @Test
    public void verifySystemUsers() throws InterruptedException{
        WebElement adminTitle = driver.findElement(By.xpath("//h5[text()='System Users']"));
        Assert.assertTrue(adminTitle.isDisplayed(), "Text System User khong hien thi");
    }

    @Test(description = "test location")
    public void testLocation() {
        Assert.assertTrue(true, "String message");

    }

    @Test
    public void verifySearch() throws InterruptedException{
        WebElement userName = driver.findElement(By.xpath("//label[text()='Username']/following::input[1]"));
        userName.sendKeys("Admin");
        WebElement searchBtn = driver.findElement(By.xpath("//button[text()=' Search ']"));
        searchBtn.click();
        Thread.sleep(3000);

        //Verify
        WebElement searchResult = driver.findElement(By.xpath("//div[@class='oxd-table-card']//div[contains(text(),'Admin')]"));
        Assert.assertTrue(searchResult.isDisplayed());
    }
    public void tearDown() {
        //Xoa du lieu moi chay xong de khong ton bo nho
        //close the browser
        //neu driver van con trong bo nho => clear
        if (driver != null) {
            driver.quit();
        }
    }
}
