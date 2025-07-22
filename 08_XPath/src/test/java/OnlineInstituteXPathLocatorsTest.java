import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OnlineInstituteXPathLocatorsTest {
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
  public void testCoursePageLocators() {

    var fifthCourseTitle = By.xpath("(//span)[5]");
    var lastCoursePeriod = By.xpath(
        "((//div[@class='baseCard__wrapper'])[8]//p)[3]");
    var parentDivsOfHashLinks = By.xpath("//a[@href='#']/parent::div");
    var fifthParentDivOfHashLink = By.xpath("(//a[@href='#']/parent::div)[5]");
    var allAncestorsOfAllCoursesTitle = By.xpath(
        "//div[@class='pageCreate__title']/ancestor::*");



    driver.navigate().to("https://qa.skillbox.ru/module16/maincatalog/");
    driver.findElement(fifthCourseTitle);
    driver.findElement(lastCoursePeriod);
    driver.findElement(parentDivsOfHashLinks);
    driver.findElement(fifthParentDivOfHashLink);
    driver.findElement(allAncestorsOfAllCoursesTitle);
  }
}