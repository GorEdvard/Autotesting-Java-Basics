import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShoeSizeFormTests {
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
  public void testValidShoeSize() {
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module03/practice1/");
    driver.findElement(By.id("size")).sendKeys("42");
    driver.findElement(By.tagName("button")).click();
    var actualResult = driver.findElement(By.id("size-success")).getText();
    var expectedResult = "В нашем магазине есть обувь вашего размера";
    Assert.assertEquals(expectedResult, actualResult);
  }

  @Test
  public void testShouldRejectShoeSizeOutOfRange() {
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module03/practice1/");
    driver.findElement(By.id("size")).sendKeys("45");
    driver.findElement(By.tagName("button")).click();
    var actualResult = driver.findElement(By.id("size-error")).getText();
    var expectedResult = "В нашем магазине нет обуви вашего размера";
    Assert.assertEquals(expectedResult, actualResult);
  }
}
