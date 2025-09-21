import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AirbnbTest {
    private WebDriver driver;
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
