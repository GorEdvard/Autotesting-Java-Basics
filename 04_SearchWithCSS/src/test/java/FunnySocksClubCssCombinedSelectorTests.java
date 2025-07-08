
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FunnySocksClubCssCombinedSelectorTests {
  private WebDriver driver;
  private By emailLocator = By.cssSelector("input#email.form-input.input-data");
  private By passwordLocator = By.cssSelector("input#password.form-input.password");
  private By buttonLocator = By.cssSelector("button#submit.form-submit");
  private By errorTextLocator = By.cssSelector("pre#error.form-error-password-email");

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
    driver.navigate().to("https://qajava.skillbox.ru/module04/homework/auth/changed.html");
    driver.findElement(emailLocator).sendKeys("@");
    driver.findElement(passwordLocator).sendKeys("123");
    driver.findElement(buttonLocator).click();
    Assert.assertTrue("Не отобразился текст с ошибкой: Некорректный email или пароль",
        driver.findElement(this.errorTextLocator).isDisplayed());
    Assert.assertEquals("Текст ошибки не соответсвует ",
        "Некорректный email или пароль",
        driver.findElement(this.errorTextLocator).getText());
  }
}
