import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//  Локаторы для сайта книжного магазина
public class SecondTest {
  private WebDriver driver;

//  Все теги div, которые являются дочерними элементами первого уровня у элемента <footer id="footer">.
  private By firstLocator = By.cssSelector("footer#footer > div");

//  Любой тег, который расположен сразу после <li id="genres">.
  private By secondLocator = By.cssSelector("li#genres+*");

//  Любые теги, которые расположены после <div class="filter-container"> (необязательно ближайший сосед).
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
