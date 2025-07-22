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

//   1. Кнопка перехода к предыдущему объявлению в слайдере
    var sliderPrevButton = By.xpath("//span[@class='da-arrows-prev']");

//   2. Кнопка «Узнать больше» в слайдере. Используйте поиск сразу по двум классам
    var sliderLearnMoreButton = By.xpath("(//a[contains(@class, 'da-link')][contains(@class, 'button')])[1]");

//   3. Все неактивные фильтры из раздела фильмов, которые есть в онлайн-кинотеатре "<a href="#noAction""
    var inactiveMovieFilters = By.xpath("//a[@href='#noAction']");

//   4. Все элементы, у которых класс начинается на слова button.
    var buttonClassElements = By.xpath("//*[starts-with(@class, 'button')]");

//   5. Кнопка «Подписаться сейчас».
    var subscribeNowButton = By.xpath("//div[contains(@class, 'container')][contains(@class, centered)]/a[@class='button']");

//   6. Все картинки клиентов из раздела «Наши клиенты».
//   Для уточнения локатора используйте указание ближайшего родительского элемента с ID.
    var clientLogoImages = By.xpath("//ul[@id='clint-slider']//img");

//   7. Необязательное задание. Все элементы с ценами тарифов, следующих после тарифа «Любительский».
    var pricesAfterAmateurPlan = By.xpath("//div[h3[text()='Любительский']]//following-sibling::div//li[@class='price']");

//   8. Необязательное задание. Все поля для ввода в форме «Скажите “Привет”», которые предшествуют полю «* Текст сообщения».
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
