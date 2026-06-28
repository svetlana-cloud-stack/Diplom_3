import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.UserCredentials;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;
import ru.yandex.praktikum.page.LoginPage;
import ru.yandex.praktikum.page.RegisterPage;
import steps.UserSteps;

public class RegistrationTest extends BaseUITest {

    private final UserSteps userSteps = new UserSteps();

    private String email;
    private String password;
    private String name;

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка, что пользователь может успешно зарегистрироваться через UI")
    public void successfulRegistrationTest() {
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        name = "Света";
        email = "sveta" + System.currentTimeMillis() + "@yandex.ru";
        password = "123456";

        mainPage.openPage();
        mainPage.clickLoginAccountButton();

        loginPage.clickRegisterLink();

        registerPage.registerUser(name, email, password);

        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем меньше 6 символов")
    @Description("Проверка ошибки для некорректного пароля. Минимальный пароль — 6 символов")
    public void registrationWithIncorrectPasswordTest() {
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        name = "Света";
        email = "sveta" + System.currentTimeMillis() + "@yandex.ru";
        password = "12345";

        mainPage.openPage();
        mainPage.clickLoginAccountButton();

        loginPage.clickRegisterLink();

        registerPage.registerUser(name, email, password);

        Assert.assertTrue(registerPage.isIncorrectPasswordErrorDisplayed());
    }

    @After
    public void deleteUserAfterTest() {
        if (email != null && password != null) {
            String token = userSteps.loginUser(new UserCredentials(email, password))
                    .then()
                    .extract()
                    .path("accessToken");

            if (token != null) {
                userSteps.deleteUser(token);
            }
        }
    }
}
