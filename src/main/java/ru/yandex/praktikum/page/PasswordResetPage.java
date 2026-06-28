package ru.yandex.praktikum.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PasswordResetPage {

    private final WebDriver driver;

    public PasswordResetPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By loginLink =
            By.xpath("//a[text()='Войти']");

    @Step("Перейти на страницу входа")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }
}
