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

//   1. Заголовок пятого курса.
    var fifthCourseTitle = By.xpath("(//span)[5]");

//   2. Элемент с учебным периодом последнего курса.
    var lastCoursePeriod = By.xpath(
        "((//div[@class='baseCard__wrapper'])[8]//p)[3]");

//   3. Необязательное задание. Все div, которые являются непосредственными родителями для ссылок с href='#'.
    var parentDivsOfHashLinks = By.xpath("//a[@href='#']/parent::div");

//   4. Необязательное задание. Преобразуйте предыдущий локатор, чтобы он возвращал пятый элемент.
    var fifthParentDivOfHashLink = By.xpath("(//a[@href='#']/parent::div)[5]");

//   5. Необязательное задание. Все родительские элементы заголовка «Все курсы».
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