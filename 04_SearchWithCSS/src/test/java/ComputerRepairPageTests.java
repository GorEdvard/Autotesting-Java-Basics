
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ComputerRepairPageTests {
  private WebDriver driver;
  private By nameLocator = By.cssSelector(".data.text");
  private By emailLocator = By.cssSelector(".data.field");
  private By textLocator = By.cssSelector(".field.text");
  private By buttonLocator = By.id("comment");
  private By messageLocator = By.className("message-header");
  private By fioLocator = By.cssSelector(".form-input.fio");
  private By streetLocator = By.cssSelector(".data.form-input.street");
  private By houseLocator = By.cssSelector(".form-input.house");
  private By flatLocator = By.cssSelector(".form-input.flat");
  private By dateLocator = By.cssSelector(".form-input.date");
  private By callMasterButtonLocator = By.cssSelector(".form-submit");
  private By resultLocator = By.cssSelector(".form-result-description");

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
  public void testFeedback() {
    driver.navigate().to("https://qajava.skillbox.ru/module04/lesson3/os.html");
    driver.findElement(nameLocator).sendKeys("Вася");
    driver.findElement(emailLocator).sendKeys("test@test.ru");
    driver.findElement(textLocator).sendKeys("Спасибо за отзыв!");
    driver.findElement(buttonLocator).click();
    Assert.assertTrue("Не отобразился текст про :Спасибо",
        driver.findElement(messageLocator).isDisplayed());
    Assert.assertEquals("Текст коментария не соответсвует ",
        "Спасибо за отзыв!", driver.findElement(messageLocator).getText());
  }

  @Test
  public void testValidFormSubmit() {
    driver.navigate().to("https://qajava.skillbox.ru/module04/lesson3/index.html");
    driver.findElement(fioLocator).sendKeys("Иванов Иван Иванович");
    driver.findElement(streetLocator).sendKeys("Лазо");
    driver.findElement(houseLocator).sendKeys("1");
    driver.findElement(flatLocator).sendKeys("1");
    driver.findElement(dateLocator).sendKeys("Среда");
    driver.findElement(callMasterButtonLocator).click();
    Assert.assertTrue("Не отобразился текст с данными клиента",
        driver.findElement(
            resultLocator).isDisplayed());
    Assert.assertEquals("Данные клиента не соответсвуют",
        "Вы ввели следующие данные:",
        driver.findElement(resultLocator).getText());
  }
}
