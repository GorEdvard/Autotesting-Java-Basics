import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class HomeTheaterXPathLocatorsTest {
  private WebDriver driver;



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
  public void getCinemaPageLocators() {

    var sliderPrevButton = By.xpath("//span[@class='da-arrows-prev']");
    var sliderLearnMoreButton = By.xpath("(//a[contains(@class, 'da-link')][contains(@class, 'button')])[1]");
    var inactiveMovieFilters = By.xpath("//a[@href='#noAction']");
    var buttonClassElements = By.xpath("//*[starts-with(@class, 'button')]");
    var subscribeNowButton = By.xpath("//div[contains(@class, 'container')][contains(@class, centered)]/a[@class='button']");
    var clientLogoImages = By.xpath("//ul[@id='clint-slider']//img");
    var pricesAfterAmateurPlan = By.xpath("//div[h3[text()='Любительский']]//following-sibling::div//li[@class='price']");
    var fieldsBeforeMessageText = By.xpath("//textarea[contains(@placeholder, 'Текст сообщения')]/preceding::input[@class='span12']");


    driver.navigate().to("https://qa.skillbox.ru/module19/");
    driver.findElement(sliderPrevButton);
    driver.findElement(sliderLearnMoreButton);
    driver.findElement(inactiveMovieFilters);
    driver.findElement(buttonClassElements);
    driver.findElement(subscribeNowButton);
    driver.findElement(clientLogoImages);
    driver.findElement(pricesAfterAmateurPlan);
    driver.findElement(fieldsBeforeMessageText);
  }
}
