import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BookstoreXPathLocatorsTest {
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
  public void testBookstorePageLocators() {
//    1.Ссылка «О магазине» в футере.
    var aboutUsLink = By.xpath("//a[@test-info='about-us']");

//    2.Заголовок «Бестселлеры».
    var bestsellersTitle = By.xpath("(//li)[3]");

//    3. Строка поиска.
    var searchInput = By.xpath("//input");

//    4. Итоговая сумма заказа в корзине.
    var cartTotalAmount = By.xpath("//div[@id='total']");

//    5. Заголовок «Ваш заказ: в корзине.
    var yourOrderTitle = By.xpath("(//div[text()='Ваш заказ: '])");

//    6. Кнопка «Отменить» на странице поиска.
    var cancelButton = By.xpath("//button[@class='filter-button']");



    driver.navigate().to("https://qajava.skillbox.ru/index.html");
    driver.findElement(aboutUsLink);
    driver.findElement(bestsellersTitle);
    driver.findElement(searchInput);
    driver.navigate().to("https://qajava.skillbox.ru/checkout.html");
    driver.findElement(cartTotalAmount);
    driver.findElement(yourOrderTitle);
    driver.navigate().to("https://qajava.skillbox.ru/search.html");
    driver.findElement(cancelButton);
  }
}
