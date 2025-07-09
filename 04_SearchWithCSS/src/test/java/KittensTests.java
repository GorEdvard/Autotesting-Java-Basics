
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class KittensTests {
  private WebDriver driver;
  private By emailLocator = By.className("email");
  private By writeToMeLocator = By.id("write-to-me");
  private By resultEmailLocator = By.className("notification-email");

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
  public void testKittens() {
    driver.navigate().to("https://qajava.skillbox.ru/module04/lesson2/changed.html");
    String email = "test@test.ru";
    driver.findElement(emailLocator).sendKeys(email);
    driver.findElement(writeToMeLocator).click();
    Assert.assertTrue("Не отображается текст про e-mail",
        driver.findElement(resultEmailLocator).isDisplayed());
    Assert.assertEquals("Неправильный текст про e-mail",
        email, driver.findElement(resultEmailLocator).getText());
  }

  @Test
  public void testKittensEmptyEmail() {
    driver.navigate().to("https://qajava.skillbox.ru/module04/lesson2/changed.html");
    driver.findElement(writeToMeLocator).click();
    Assert.assertEquals("Неправильный текст про e-mail",
        "", driver.findElement(resultEmailLocator).getText());
  }
}
