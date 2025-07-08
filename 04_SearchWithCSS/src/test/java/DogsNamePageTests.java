
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DogsNamePageTests {
  private WebDriver driver;
  private By emailLocator = By.name("email");
  private By sendMeLocator = By.id("sendMe");
  private By resultEmailLocator = By.className("your-email");
  private By radioButtonGirlLocator = By.id("girl");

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
  public void testDogsName() {
    driver.navigate().to("https://qajava.skillbox.ru/module04/lesson2/practice/");
    var email = "test@test.ru";
    driver.findElement(emailLocator).sendKeys(email);
    driver.findElement(sendMeLocator).click();
    Assert.assertTrue("Не отображается текст про e-mail",
        driver.findElement(resultEmailLocator).isDisplayed());
    Assert.assertEquals("Неправильный текст про e-mail", email,
        driver.findElement(resultEmailLocator).getText());
  }

  @Test
  public void verifyFemaleDogName() {
    driver.navigate().to("https://qajava.skillbox.ru/module04/lesson2/practice/");
    var email = "test@test.ru";
    driver.findElement(radioButtonGirlLocator).click();
    driver.findElement(emailLocator).sendKeys(email);
    driver.findElement(sendMeLocator).click();
    Assert.assertTrue("Не отображается текст про e-mail",
        driver.findElement(resultEmailLocator).isDisplayed());
    Assert.assertEquals("Неправильный текст про e-mail",
        email, driver.findElement(resultEmailLocator).getText());
  }
}

