import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonTest {
    private WebDriver driver;
    private final static String BASE_URL = "https://www.amazon.com/";
    private final static By btnContinueShoppingLct = By.xpath("//button[@alt='Continue shopping']");
    private final static By txtSearchLct = By.id("twotabsearchtextbox");

    @BeforeTest
    public void setDriver() throws InterruptedException{
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //Truy cap amazon Web
        driver.get(BASE_URL);
        driver.findElement(btnContinueShoppingLct).click();
        Thread.sleep(2000);

    }
    @Test
    public void testSearchResult() throws InterruptedException{
        WebElement searchbox = driver.findElement(txtSearchLct);
        searchbox.sendKeys("Adidas");

        //C1: send key tu ban phim. Do searchbox nam trong Form nen dung submit thay vi click;
        searchbox.submit();
        Thread.sleep(2000);
        //C2: Click vao icon search
        //Im span cua text chua 10000
        WebElement txtResults = driver.findElement(By.xpath("//span[contains(text(), '10,000 results for')]"));
        Assert.assertTrue(txtResults.isDisplayed());

    }
    @Test
    public void testMenOption() throws InterruptedException{
        WebElement filterMen = driver.findElement(By.xpath("//span[text()='Men']"));
        filterMen.click();
    }
    @AfterTest
    public void tearDown() {
        if(driver !=null){
            driver.quit();
        }
    }

}
