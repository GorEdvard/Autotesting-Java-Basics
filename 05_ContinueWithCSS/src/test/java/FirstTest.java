import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// Локаторы для сайта книжного магазина
public class FirstTest {
    private WebDriver driver;

//    Локатор для элемента <a href="" test-info="about-us">О магазине</a>.
//    Осуществите поиск только по атрибуту test-info, равному about-us.
    private By firstLocator = By.cssSelector("[test-info = 'about-us']");

//    Локатор на для всех элементов с тегом a и с атрибутом href с пустым значением, то есть равным «».
    private By secondLocator = By.cssSelector("a[href = '']");

//    Локатор для всех элементов с тегом option и с атрибутом selected.
//    Осуществите поиск только по атрибуту selected.
    private By thirdLocator = By.cssSelector("option[selected]");

//    Локатор для элемента <div class="book-price">.
//    Осуществите поиск одновременно по тегу и классу, равному book-price.
    private By fourthLocator = By.cssSelector("div.book-price");

//    Локатор для всех элементов с тегом button и с атрибутом class, начинающимся на book.
    private By fifthLocator = By.cssSelector("button[class^='book']");

//    Локатор для всех элементов, у которых атрибут class заканчивается на main.
    private By sixthLocator = By.cssSelector("[class$='main']");

//    Локатор для всех элементов с тегом a и с атрибутом class, содержащим в себе слово menu.
    private By seventhLocator = By.cssSelector("a[class*= 'menu']");



    @Before
    public  void setUp() {
        System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void validateLoginForm() {
        driver.navigate().to("https://qajava.skillbox.ru/search.html");
        driver.findElement(firstLocator);
        driver.findElement(secondLocator);
        driver.findElement(thirdLocator);
        driver.findElement(fourthLocator);
        driver.findElement(fifthLocator);
        driver.navigate().to("https://qajava.skillbox.ru/index.html");
        driver.findElement(sixthLocator);
        driver.findElement(seventhLocator);
    }
}