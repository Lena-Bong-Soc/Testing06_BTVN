import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HrmAdminPageTest {
    WebDriver driver;
    WebDriverWait wait;
    //BTVN xac dinh locator trang admin cua orangeHRM
    //1
    By lbAdmin = By.xpath("//span[text()='Admin']");
    //2
    By lbPIM = By.xpath("//span[text()='PIM']");
    //3
    By lbLeave = By.xpath("//span[text()='Leave']");
    //4
    By txtUsername = By.xpath("//label[text()='Username']/../following-sibling::div/input");
    //5
    By ddUserRole = By.xpath("//label[text()='User Role']/../following-sibling::div//div[@class='oxd-select-text oxd-select-text--active']");
    //6
    By opESS = By.xpath("//div[text()='ESS' and @class='oxd-select-text-input']");
    //7
    By opAdmin = By.xpath("//div[text()='Admin' and @class='oxd-select-text-input']");
    //8
    By txtEmployeeName = By.xpath("//input[@placeholder='Type for hints...']");
    //9
    By btnReset = By.xpath("//button[text()=' Reset ']");
    //10
    By btnSearch = By.xpath("//button[text()=' Search ']");
    //11
    By lbUserManagement = By.xpath("//span[text()='User Management ']");
    //12,13: không thấy username tên bala22
    //14
    By iconTrashBin = By.xpath("//i[@class='oxd-icon bi-trash'][1]");
    //15
    By iconPen = By.xpath("//i[@class='oxd-icon bi-pencil-fill'][1]");
    //16
    By lbUserRole = By.xpath("//div[text()='User Role']");
    //17
    By lbEmployeeName = By.xpath("//div[text()='Employee Name']");
    //18
    By titleUserManagement = By.xpath("//h6[text()='User Management']");
    //19
    By iconArrow1 = By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']");
    //20
    By iconArrow2 = By.xpath("//i[@class='oxd-icon bi-caret-up-fill']");
    //21
    By btnAdd = By.xpath("//button[text()=' Add ']");

    private final static String BASE_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private final static String USERNAME = "Admin";
    private final static String PASSWORD = "admin123";
    //Locator Login page
    private final static By USERNAME_LCT = By.name("username");
    private final static By PASSWORD_LCT = By.name("password");
    private final static By LOGIN_BTN_LCT = By.xpath("//button[@type='submit']");

    //Locator Dashboard page
    private final static By ADMIN_LCT = By.xpath("//span[text()='Admin']");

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
        Thread.sleep(3000);
        WebElement menu = driver.findElement(By.xpath("//span[text()='Admin']"));
        menu.click();
        Thread.sleep(2000);


    }
    @Test
    public void titleAdminDisplay() throws InterruptedException{
        driver.findElement(ADMIN_LCT).click();
        Thread.sleep(2000);
        WebElement adminTitle = driver.findElement(By.xpath("//h6[text()='Admin']"));
        Assert.assertTrue(adminTitle.isDisplayed(), "Sai trang hien thi");

    }
    @AfterTest
    public void tearDown(){
        if(driver !=null){
            driver.quit();
        }
    }

}



