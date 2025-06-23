import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTests {

  @Test
  public void testHelloVasya() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module01/");
    driver.findElement(By.name("name")).sendKeys("Вася");
    driver.findElement(By.className("button")).click();
    var actualResult = driver.findElement(By.className("start-screen__res")).getText();
    var expectedResult = "Привет, Вася!";
    Assert.assertEquals(expectedResult, actualResult);
    driver.quit();
  }

  @Test
  public void testEmptyValue() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module01/");
    driver.findElement(By.className("button")).click();
    var actualResult = driver.findElement(By.className("start-screen__res")).getText();
    var expectedResult = "Привет, !";
    Assert.assertEquals(expectedResult, actualResult);
    driver.quit();
  }

  @Test
  public void test1HelloMaxim() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
    driver.findElement(By.name("name")).sendKeys("Максим");
    driver.findElement(By.name("email")).sendKeys("test@test.ru");
    driver.findElement(By.name("phone")).sendKeys("+792134554");
    driver.findElement(By.className("button")).click();
    var actualResult = driver.findElement(By.className("start-screen__res")).getText();
    var expectedResult = "Здравствуйте, Максим.\n"
        + "На вашу почту (test@test.ru) отправлено письмо.\n"
        + "Наш сотрудник свяжется с вами по телефону: +792134554.";
    Assert.assertEquals(expectedResult, actualResult);
    driver.quit();
  }

  @Test
  public void test2EmptyValues() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
    driver.findElement(By.className("button")).click();
    var actualResult = driver.findElement(By.className("start-screen__res")).getText();
    var expectedResult = "Здравствуйте, .\n"
        + "На вашу почту () отправлено письмо.\n"
        + "Наш сотрудник свяжется с вами по телефону: .";
    Assert.assertEquals(expectedResult, actualResult);
    driver.quit();
  }

  @Test
  public void test3ShouldRejectNameWithDigits() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
    driver.findElement(By.name("name")).sendKeys("415");
    driver.findElement(By.name("email")).sendKeys("test@test.ru");
    driver.findElement(By.name("phone")).sendKeys("+792134554");
    driver.findElement(By.className("button")).click();
    var actualResult = driver.findElement(By.className("start-screen__res")).getText();
    var expectedResult = "Здравствуйте, 415.\n"
        + "На вашу почту (test@test.ru) отправлено письмо.\n"
        + "Наш сотрудник свяжется с вами по телефону: +792134554.";
    Assert.assertEquals(expectedResult, actualResult);
    driver.quit();
  }
  @Test
  public void test4ShouldRejectPhoneNumberWithLetters() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
    driver.findElement(By.name("name")).sendKeys("Андрей");
    driver.findElement(By.name("email")).sendKeys("test@test.ru");
    driver.findElement(By.name("phone")).sendKeys("Привет");
    driver.findElement(By.className("button")).click();
    var actualResult = driver.findElement(By.className("start-screen__res")).getText();
    var expectedResult = "Здравствуйте, Андрей.\n"
        + "На вашу почту (test@test.ru) отправлено письмо.\n"
        + "Наш сотрудник свяжется с вами по телефону: Привет.";
    Assert.assertEquals(expectedResult, actualResult);
    driver.quit();
  }
  @Test
  public void test5ShouldShowErrorWhenEmailIsEmpty() {
    System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
    driver.findElement(By.name("name")).sendKeys("Андрей");
    driver.findElement(By.name("email")).sendKeys("");
    driver.findElement(By.name("phone")).sendKeys("+792134554");
    driver.findElement(By.className("button")).click();
    var actualResult = driver.findElement(By.className("start-screen__res")).getText();
    var expectedResult = "Здравствуйте, Андрей.\n"
        + "На вашу почту () отправлено письмо.\n"
        + "Наш сотрудник свяжется с вами по телефону: +792134554.";
    Assert.assertEquals(expectedResult, actualResult);
    driver.quit();
  }
}