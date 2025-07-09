import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThirdTest {
  private WebDriver driver;
  private By firstLocator = By.cssSelector("section.important-section-block[for= 'main-header-page'] > h1:first-child");
  private By secondLocator = By.cssSelector("form.form#login-form > p:last-child");
  private By thirdLocator = By.cssSelector("body > *:nth-child(3)");
  private By fourthLocator = By.cssSelector("div.footer__menuList > a:nth-of-type(1)");
  private By fifthLocator = By.cssSelector("div.footer__menu > div.footer__menuList:first-child > a:nth-of-type(1)");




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
    driver.navigate().to("https://qajava.skillbox.ru/module05/auth/index.html/");
    driver.findElement(firstLocator);
    driver.findElement(secondLocator);
    driver.findElement(thirdLocator);
    driver.findElement(fourthLocator);
    driver.findElement(fifthLocator);
  }
}
