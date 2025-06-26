import java.util.List;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShareFavoritesPageTests {
  private static WebDriver driver;

  @BeforeClass
  public static void setUp() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    driver = new ChromeDriver();
  }

  @AfterClass
  public static void tearDown() {
    driver.quit();
  }

  @Test
  public void testSaveAndShowFavorites() {
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module07/practice3/");
    driver.findElement(By.name("films")).sendKeys("Интерстеллар");
    driver.findElement(By.name("serials")).sendKeys("Пацаны");
    driver.findElement(By.id("save")).click();
    driver.findElement(By.id("two")).click();
    driver.findElement(By.id("save")).click();
    driver.findElement(By.id("ok")).click();
    var actualMovieResult = driver.findElement(By.id("best_films"));
    var expectedMovieResult = "Интерстеллар";
    Assert.assertEquals(expectedMovieResult, actualMovieResult.getText());
    var actualSerialsResult = driver.findElement(By.id("best_serials"));
    var expectedSerialsResult = "Пацаны";
    Assert.assertEquals(expectedSerialsResult, actualSerialsResult.getText());
  }

  @Test
  public void testEmptyValues() {
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module07/practice3/");
    driver.findElement(By.id("save")).click();
    driver.findElement(By.id("two")).click();
    driver.findElement(By.id("save")).click();
    driver.findElement(By.id("ok")).click();
    var actualModuleResult = driver.findElement(By.className("module__result"));
    var expectedModuleResult = "Ваши любимые фильмы:\n"
        + "Ваши любимые сериалы:\n"
        + "Я люблю смотреть фильмы:\n"
        + "Возраст:";
    Assert.assertEquals(expectedModuleResult, actualModuleResult.getText());
  }


  @Test
  public void testUserPreferencesFlow() {
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module07/practice3/");
    driver.findElement(By.name("films")).sendKeys("Интерстеллар");
    driver.findElement(By.name("serials")).sendKeys("Пацаны");
    driver.findElement(By.id("save")).click();
    driver.findElement(By.id("two")).click();
    List<WebElement> checkboxes = driver.findElements(By.className("fake-checkbox"));
    checkboxes.get(1).click();
    checkboxes.get(2).click();
    List<WebElement> radiobuttons = driver.findElements(By.tagName("span"));
    radiobuttons.get(3).click();
    driver.findElement(By.id("save")).click();
    driver.findElement(By.id("ok")).click();
    var actualResult = driver.findElement(By.className("module__result")).getText();
    var expectedResult = "Ваши любимые фильмы:\n"
        + "Интерстеллар\n"
        + "\n"
        + "Ваши любимые сериалы:\n"
        + "Пацаны\n"
        + "\n"
        + "Я люблю смотреть фильмы:\n"
        + "С английскими субтитрами, В оригинале\n"
        + "\n"
        + "Возраст:\n"
        + "31-35";
    Assert.assertEquals("Ожидается что будет выбранно 2 верных чекбокса и "
            + "будет указан диапазон выбранного возраста"
        ,expectedResult, actualResult);
  }
}
