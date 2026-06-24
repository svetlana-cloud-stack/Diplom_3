package ru.yandex.praktikum.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    public WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // ЛОКАТОРЫ

    // кнопка "Войти в аккаунт"
    private By loginAccountButton = By.xpath("//button[contains(text(),'Войти в аккаунт')]");
    private By myProfileBtn = By.xpath("//p[text()='Личный Кабинет']");
    private By orderButton = By.xpath("//button[contains(text(),'Оформить заказ')]");

    // МЕТОДЫ

    // открыть главную страницу
    public void openPage() {
        driver.get("https://stellarburgers.education-services.ru/");
    }

    // клик по кнопке "Войти в аккаунт"
    public void clickLoginAccountButton() {
        driver.findElement(loginAccountButton).click();
    }

    public void clickMyProfileBtn() {
        driver.findElement(myProfileBtn).click();
    }

    public boolean isOrderButtonDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderButton));
        return driver.findElement(orderButton).isDisplayed();
    }

}

