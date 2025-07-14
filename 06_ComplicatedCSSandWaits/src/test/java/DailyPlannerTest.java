import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DailyPlannerTest {
  private WebDriver driver;
  private WebDriverWait wait;

//  Локаторы.
private final By noteInCenter = By.cssSelector("button.articlePreview__link");
private final By rightPanelNoteLocator = By.cssSelector("div.vb-content>div.articlePreview.pageArticle__articlePreview:first-child");
private final By titleLocator = By.cssSelector("div.pageArticle__sidebarList.vb.vb-invisible>div.vb-content>div.articlePreview.pageArticle__articlePreview:first-child>div.articlePreview__content>p.articlePreview__title");
private final By textLocator = By.cssSelector("div.pageArticle__sidebarList.vb.vb-invisible>div.vb-content>div.articlePreview.pageArticle__articlePreview:first-child > div.articlePreview__content > p.articlePreview__text");
private final By deleteButtonLocator = By.cssSelector("div.pageArticle__buttons>button.pageArticle__button:nth-of-type(2) svg.pageArticle__icon");
private final By secondNoteLocator = By.cssSelector("div.vb-content>div.articlePreview.pageArticle__articlePreview");

  @Before
  public void setUp() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    wait = new WebDriverWait(driver, 8);
  }

  @After
  public void tearDown() {
    driver.quit();
  }



  @Test
  public void testDeleteAndCheckEmpty() {
    driver.navigate().to("https://qa.skillbox.ru/module15/bignotes/#/statistic");
    driver.findElement(noteInCenter).click();

    Assert.assertTrue("Запись не отображается", driver.findElement(rightPanelNoteLocator).isDisplayed());

    var expected = "План на следующий месяц";
    var  actualTitle = driver.findElement(titleLocator).getText();
    Assert.assertEquals("Неправильный заголовок записи", expected, actualTitle);

    var expectedText = "Прочитать книгу «Искусство цвета».";
    var actualText = driver.findElement(textLocator).getText();
    Assert.assertEquals("Неверный текст записи",expectedText, actualText);

    driver.findElement(deleteButtonLocator).click();
    driver.findElement(secondNoteLocator).click();
    driver.findElement(deleteButtonLocator).click();
    wait.until(ExpectedConditions.invisibilityOfElementLocated(rightPanelNoteLocator));
    Assert.assertTrue("Запись отображается", driver.findElements(rightPanelNoteLocator).isEmpty());
  }
}