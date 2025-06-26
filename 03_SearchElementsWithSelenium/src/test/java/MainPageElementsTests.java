import java.util.List;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainPageElementsTests {

  private static WebDriver driver;

  @BeforeClass
  public static void setUp() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    driver = new ChromeDriver();
  }

  @AfterClass
  public static void tearDown() {
    driver.quit();
  }


  @Test
  public void shouldDisplayRequiredElements() {
    driver.navigate().to("https://qajava.skillbox.ru/");
    driver.findElement(By.linkText("Обратная связь"));
    driver.findElement(By.linkText("Предзаказы"));
    driver.findElement(By.className("book-add"));
    driver.findElement(By.id("cart_count"));
    driver.findElement(By.id("genres"));
    driver.findElement(By.id("search-input"));
  }


  @Test
  public void testFifteenBookInfoDivsFound() {
    driver.navigate().to("https://qajava.skillbox.ru/");
    List<WebElement> bookElements = driver.findElements(By.className("book-info"));
    var actualBooksCount = bookElements.size();
    var expectedBookCount = 15;
    Assert.assertEquals("Колличество найденных элементов не: 15 "
        , expectedBookCount, actualBooksCount);
  }
}
