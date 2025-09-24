import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AirbnbTest {
    private WebDriver driver;
    //BTVN airBnb
    //1
    By lbAirBnb = By.xpath("//span[text()='airbnb']");
    //2
    By lbHome = By.xpath("//a[text()='Home']");
    //3
    By lbAbout = By.xpath("//a[text()='Home']");
    //4
    By iconAvt = By.xpath("//img[@class='h-10']");
    //5
    By diaDiem = By.xpath("//p[text()='Địa điểm']/..");
    //6
    By dateTime = By.xpath("//div[@class='col-span-4 flex-1 smm:h-16 p-3 flex flex-col justify-center items-center cursor-pointer relative']");
    //7
    By themKhach = By.xpath("//p[text()='Thêm khách']");
    //8
    By iconPlus = By.xpath("//div[text()='+']");
    //9
    By iconMinus = By.xpath("//div[text()='i']");
    //10
    By hoChiMinh = By.xpath("");
    private String HOME_URL = "https://demo4.cybersoft.edu.vn/";
    private By themSLKhach = By.xpath("Khách");
    private By loaiNoiOLct = By.xpath("//button[text()='Loại nơi ở']");

    // tổ tiên đi lên    h2[text()='Hồ Chí Minh']/ancestor::*
    // Đi lên   h2[text()='Hồ Chí Minh']/preceding::*
    //h2[text()='Hồ Chí Minh']/following::*
//h2[text()='Hồ Chí Minh']/following-sibling::p
    //h2[text()='Hồ Chí Minh']/following-sibling::p/preceding-sibling::h2
    //a[@href='/rooms/ho-chi-minh'])[1]/descendant::*
    //a[@href='/rooms/ho-chi-minh' and .//h2[text()='Hồ Chí Minh']]
    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();


    }

    @Test
    public void goToHomePage() throws InterruptedException {
        driver.get(HOME_URL);
        Thread.sleep(2000);
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
