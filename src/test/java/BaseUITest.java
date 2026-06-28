import io.restassured.RestAssured;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.praktikum.page.MainPage;



import static data.UserData.BASE_URI;

public class BaseUITest {

    protected WebDriver driver;
    protected MainPage mainPage;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URI;

//  Для запуска тестов в Яндекс Браузере:
//        System.setProperty("webdriver.chrome.driver",
//                "C:\\Users\\galin\\Desktop\\yandexdriver.exe");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
