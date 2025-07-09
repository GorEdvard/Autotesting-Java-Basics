import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest {
    private WebDriver driver;
    private By firstLocator = By.cssSelector("[test-info = 'about-us']");
    private By secondLocator = By.cssSelector("a[href = '']");
    private By thirdLocator = By.cssSelector("option[selected]");
    private By fourthLocator = By.cssSelector("div.book-price");
    private By fifthLocator = By.cssSelector("button[class^='book']");
    private By sixthLocator = By.cssSelector("[class$='main']");
    private By seventhLocator = By.cssSelector("a[class*= 'menu']");



    @Before
    public  void setUp() {
        System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void validateLoginForm() {
        driver.navigate().to("https://qajava.skillbox.ru/search.html");
        driver.findElement(firstLocator);
        driver.findElement(secondLocator);
        driver.findElement(thirdLocator);
        driver.findElement(fourthLocator);
        driver.findElement(fifthLocator);
        driver.navigate().to("https://qajava.skillbox.ru/index.html");
        driver.findElement(sixthLocator);
        driver.findElement(seventhLocator);
    }
}