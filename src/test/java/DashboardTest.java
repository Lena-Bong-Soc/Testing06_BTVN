import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DashboardTest {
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


    @BeforeTest
    public void setUp() throws InterruptedException {
        //Tao chromedriver
        WebDriverManager.chromedriver().setup();

        //Option de tuy chinh version cua driver
        //driver = new ChromeDriver(); //Cach 2 ngan gon
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Mo to man hinh
        driver.manage().window().maximize();

        //Login truoc khi test dashboard
        driver.get(BASE_URL);
        Thread.sleep(3000);
        //Fill username va password
        WebElement username = driver.findElement(USERNAME_LCT);
        username.sendKeys(USERNAME);
        WebElement password = driver.findElement(PASSWORD_LCT);
        password.sendKeys(PASSWORD);
        //Click login button
        WebElement loginBtn = driver.findElement(LOGIN_BTN_LCT);
        loginBtn.click();
        Thread.sleep(10000);

    }

    //Priority: Define thu tu uu tien cua tcs
    //Kiem tra logo trong trang dashboard có hien thi hay khong
    @Test
    public void testLogoSideBar() throws  InterruptedException{
        //Tim element chua logo
        //Luu y: neu trong element khong co infor nhu la id, name, class name
        //=> Tim element cha lien ke element dang xet
        WebElement logo = driver.findElement(By.className("oxd-brand-banner"));
        Assert.assertTrue(logo.isDisplayed(), "Logo khong hien thi");
        //Tcs2
        String[] menuItems = {
                "Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance",
                "Dashboard", "Directory", "Maintenance", "Claim", "Buzz"

        };
        for(String menuName: menuItems){
            WebElement menu = driver.findElement(By.xpath("//span[text()='"+ menuName + "']"));
            Assert.assertTrue(menu.isDisplayed(), "Menu " + menuName + "Khong hien thi");
        }

        //Cach 2
//        List<WebElement> listMenuBar = driver.findElements(By.className("oxd-main-menu-item--name"));
//        boolean compareMenuBar = true;
//        for(int i=0; i<listMenuBar.size();i++){
//            if (listMenuBar.get(i).getText().equals(menuItems[i])){
//            }
//            else {
//                compareMenuBar = false;
//                break;
//            }}
//        System.out.println(compareMenuBar);
//        Assert.assertTrue(compareMenuBar);

    }

//    @Test(priority = 1)
//    public void navigateToAdmin() throws InterruptedException {
//        //Navigate to Admin
//        WebElement adminBtn = driver.findElement(ADMIN_LCT);
//        adminBtn.click();
//        Thread.sleep(3000);
//    }

    @AfterTest
    public void tearDown() {
        //Xoa du lieu moi chay xong de khong ton bo nho
        //close the browser
        //neu driver van con trong bo nho => clear
        if (driver != null) {
              driver.quit();
        }
    }
    @Test
    public void testHeaderDashboard() throws InterruptedException{
      //  Thread.sleep(2000);
        WebElement dashboardTitle = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tieu de Dashboard khong hien thi");

        WebElement userDropdown = driver.findElement(By.cssSelector("li.oxd-userdropdown"));
        Assert.assertTrue(userDropdown.isDisplayed(),"Dropdown khong hien thi");
    }
}
