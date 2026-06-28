import data.UserData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.UserCredentials;
import model.UserModel;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.page.LoginPage;
import ru.yandex.praktikum.page.MainPage;
import ru.yandex.praktikum.page.PasswordResetPage;
import ru.yandex.praktikum.page.RegisterPage;
import steps.UserSteps;

public class LoginTest extends BaseUITest {

    private UserSteps userSteps;
    private UserModel user;
    private String accessToken;

    private final String email = UserData.EMAIL;
    private final String password = UserData.PASSWORD;
    private final String name = UserData.NAME;

    @Before
    public void createUser() {
        userSteps = new UserSteps();
        user = new UserModel(email, password, name);

        userSteps.createUser(user);

        Response loginResponse = userSteps.loginUser(new UserCredentials(email, password));
        accessToken = loginResponse.path("accessToken");
    }

    @After
    public void deleteUser() {
        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Вход через кнопку Войти в аккаунт")
    @Description("Проверка успешного входа пользователя по кнопке Войти в аккаунт на главной странице")
    public void loginFromMainPageButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.openPage();
        mainPage.clickLoginAccountButton();

        loginPage.login(email, password);

        Assert.assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через Личный кабинет")
    @Description("Проверка успешного входа пользователя через кнопку Личный кабинет")
    public void loginFromPersonalAccountButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.openPage();
        mainPage.clickMyProfileBtn();

        loginPage.login(email, password);

        Assert.assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через форму регистрации")
    @Description("Проверка успешного входа пользователя через ссылку Войти на странице регистрации")
    public void loginFromRegistrationFormTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.openPage();
        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();
        registerPage.clickLoginLink();

        loginPage.login(email, password);

        Assert.assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через восстановление пароля")
    @Description("Проверка успешного входа пользователя через ссылку Войти на странице восстановления пароля")
    public void loginFromPasswordResetFormTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        PasswordResetPage passwordResetPage = new PasswordResetPage(driver);

        mainPage.openPage();
        mainPage.clickLoginAccountButton();
        loginPage.clickResetPasswordLink();
        passwordResetPage.clickLoginLink();

        loginPage.login(email, password);

        Assert.assertTrue(mainPage.isOrderButtonDisplayed());
    }
}
