import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//  Локаторы для сайта "клуба любителей весёлых носков"
public class ThirdTest {
  private WebDriver driver;

//  Первый тег h1, находящийся сразу на первом уровне вложенности внутри <section class="important-section-block" for="main-header-page">.
//  Поиск по первому child.
  private By firstLocator = By.cssSelector("section.important-section-block[for= 'main-header-page'] > h1:first-child");

//  Последний тег p, находящийся сразу на первом уровне вложенности внутри <form class="form" id="login-form">.
//  Поиск по child.
  private By secondLocator = By.cssSelector("form.form#login-form > p:last-child");

//  Любой тег, который является третьим дочерним элементом первого уровня тега <body>.
//  Поиск по child.
  private By thirdLocator = By.cssSelector("body > *:nth-child(3)");

//  Все элементы с тегом <a>, которые являются первым элементом своего родителя <div class="footer__menuList">.
//  Поиск по type.
  private By fourthLocator = By.cssSelector("div.footer__menuList > a:nth-of-type(1)");

//  По желанию: найдите элемент с тегом <a>, который является первым дочерним элементом данного типа у своего родителя <div class="footer__menuList">,
//  при этом <div class="footer__menuList"> является первым дочерним элементом у своего родителя <div class="footer__menu">.
//  Составленный поиск должен вернуть ровно один найденный элемент.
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
