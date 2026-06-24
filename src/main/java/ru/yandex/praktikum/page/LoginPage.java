package ru.yandex.praktikum.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    public WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // ЛОКАТОРЫ
    private By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private By passwordFiled = By.xpath("//input[@name='Пароль']");
    private By loginButton = By.xpath("//button[text()='Войти']");

    // ссылка "Зарегистрироваться"
    private By registerLink = By.xpath("//a[contains(text(),'Зарегистрироваться')]");
    private By resetPasswordLink = By.xpath("//a[contains(text(),'Восстановить пароль')]");

    // МЕТОДЫ

    // клик по ссылке "Зарегистрироваться"
    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }
    public boolean isLoginButtonDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(loginButton));
        return driver.findElement(loginButton).isDisplayed();
    }

    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void setPassword(String password) {
        driver.findElement(passwordFiled).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    public void clickResetPasswordLink() {
        driver.findElement(resetPasswordLink).click();
    }
}
