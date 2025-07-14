import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//Задание 2.Составить CSS-локаторы для сайта заказа такси.
public class TaxiPageTest {
  private WebDriver driver;

//  Тег input, у которого нет атрибута id.
  private final By firstLocator = By.cssSelector("input:not([id])");

//  Все теги "p", у которых одновременно выполняются два условия:
//class начинается на слово form;
//class НЕ заканчивается на слово error.
  private final By secondLocator = By.cssSelector("p[class^='form']:not([class$='error'])");

//  Найти <div class="form-inner">, у него найдите первый по счёту элемент такого типа:
//  <p class="form-row">.
  private final By thirdLocator = By.cssSelector("div.form-inner p.form-row:first-of-type");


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
  public void testSelectors() {
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module04/practice1/");
    driver.findElement(firstLocator);
    driver.findElement(secondLocator);
    driver.findElement(thirdLocator);
  }

}
