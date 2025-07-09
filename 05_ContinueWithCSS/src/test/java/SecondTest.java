import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondTest {
  private WebDriver driver;
  private By firstLocator = By.cssSelector("footer#footer > div");
  private By secondLocator = By.cssSelector("li#genres+*");
  private By thirdLocator = By.cssSelector("div.filter-container~ *");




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
  public void validateLoginForm() {
    driver.navigate().to("https://qajava.skillbox.ru/index.html");
    driver.findElement(firstLocator);
    driver.findElement(secondLocator);
    driver.navigate().to("https://qajava.skillbox.ru/search.html");
    driver.findElement(thirdLocator);
  }
}
