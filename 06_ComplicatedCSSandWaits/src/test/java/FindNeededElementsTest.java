import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//  Задание 1. Поиск локаторов.
public class FindNeededElementsTest {
  private WebDriver driver;

  private final By firstLocator = By.cssSelector("section.header > div > p");
  private final By secondLocator = By.cssSelector("section.header > p:nth-of-type(1)");
  private final By thirdLocator = By.cssSelector("section.header > p:nth-of-type(2)");
  private final By fourthLocator = By.cssSelector("main>div.mainText.text a");
  private final By fifthLocator = By.cssSelector("div.text>a");
  private final By sixthLocator = By.cssSelector("section>div.text:nth-of-type(2)>a");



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
  public void testOne() {
    driver.navigate().to("");
    driver.findElement(firstLocator);
    driver.findElement(secondLocator);
    driver.findElement(thirdLocator);
    driver.findElement(fourthLocator);
    driver.findElement(fifthLocator);
    driver.findElement(sixthLocator);
  }
}
