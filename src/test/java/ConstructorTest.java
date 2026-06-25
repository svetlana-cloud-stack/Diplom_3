import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Test;
import ru.yandex.praktikum.page.MainPage;

public class ConstructorTest extends BaseUITest {

    @Test
    @DisplayName("Переход к разделу Булки")
    @Description("Проверка перехода к разделу Булки в конструкторе")
    public void switchToBunsSectionTest() {
        MainPage mainPage = new MainPage(driver);

        mainPage.openPage();
        mainPage.clickSaucesTab();
        mainPage.waitActiveTabText("Соусы");
        mainPage.clickBunsTab();
        mainPage.waitActiveTabText("Булки");

        Assert.assertEquals("Булки", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу Соусы")
    @Description("Проверка перехода к разделу Соусы в конструкторе")
    public void switchToSaucesSectionTest() {
        MainPage mainPage = new MainPage(driver);

        mainPage.openPage();
        mainPage.clickSaucesTab();
//        mainPage.waitActiveTabText("Соусы");

        Assert.assertEquals("Соусы", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу Начинки")
    @Description("Проверка перехода к разделу Начинки в конструкторе")
    public void switchToFillingsSectionTest() {
        MainPage mainPage = new MainPage(driver);

        mainPage.openPage();
        mainPage.clickFillingsTab();
//        mainPage.waitActiveTabText("Начинки");

        Assert.assertEquals("Начинки", mainPage.getActiveTabText());
    }
}
