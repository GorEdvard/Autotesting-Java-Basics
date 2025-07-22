import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BookstoreXPathLocatorsTest {
  private WebDriver driver;


  @Before
  public void setUp() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    driver = new ChromeDriver();
  }

  @After
  public void tearDown() {
    driver.quit();
  }


  @Test
  public void testBookstorePageLocators() {
    var aboutUsLink = By.xpath("//a[@test-info='about-us']");
    var bestsellersTitle = By.xpath("(//li)[3]");
    var searchInput = By.xpath("//input");
    var cartTotalAmount = By.xpath("//div[@id='total']");
    var yourOrderTitle = By.xpath("(//div[text()='Ваш заказ: '])");
    var cancelButton = By.xpath("//button[@class='filter-button']");



    driver.navigate().to("https://qajava.skillbox.ru/index.html");
    driver.findElement(aboutUsLink);
    driver.findElement(bestsellersTitle);
    driver.findElement(searchInput);
    driver.navigate().to("https://qajava.skillbox.ru/checkout.html");
    driver.findElement(cartTotalAmount);
    driver.findElement(yourOrderTitle);
    driver.navigate().to("https://qajava.skillbox.ru/search.html");
    driver.findElement(cancelButton);
  }
}
