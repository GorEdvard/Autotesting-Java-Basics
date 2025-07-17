import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//  Задание 1. Поиск локаторов.
public class FindNeededElementsTest {
  private WebDriver driver;

  private final By pTagsLocator = By.cssSelector("section.header p");
  private final By sectionLinksWithoutThirdLocator = By.cssSelector("section .mainText a, section > div.text > a:first-of-type");
  private final By currentYearLinkLocator = By.cssSelector("div.text:nth-of-type(2) > a");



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
    driver.findElement(pTagsLocator);
    driver.findElement(sectionLinksWithoutThirdLocator);
    driver.findElement(currentYearLinkLocator);
  }
}
