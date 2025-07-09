
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FunnySocksClubTests {
  private WebDriver driver;
  private By emailLocator = By.id("email");
  private By passwordLocator = By.name("password");
  private By buttonLocator = By.className("form-submit");
  private By errorTextLocator = By.tagName("pre");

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
    driver.navigate().to("https://qajava.skillbox.ru/module04/homework/auth/index.html");
    driver.findElement(emailLocator).sendKeys("@");
    driver.findElement(passwordLocator).sendKeys("123");
    driver.findElement(buttonLocator).click();
    Assert.assertTrue("Не отобразился текст с ошибкой: Некорректный email или пароль",
        driver.findElement(errorTextLocator).isDisplayed());
    Assert.assertEquals("Текст ошибки не соответсвует ",
        "Некорректный email или пароль",
        driver.findElement(errorTextLocator).getText());
  }
}

