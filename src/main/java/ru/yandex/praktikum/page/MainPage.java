package ru.yandex.praktikum.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import io.qameta.allure.Step;


public class MainPage {
    public WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // ЛОКАТОРЫ

    private By loginAccountButton = By.xpath("//button[contains(text(),'Войти в аккаунт')]");
    private By myProfileBtn = By.xpath("//p[text()='Личный Кабинет']");
    private By orderButton = By.xpath("//button[contains(text(),'Оформить заказ')]");

    private By bunsTab = By.xpath("//span[text()='Булки']");
    private By saucesTab = By.xpath("//span[text()='Соусы']");
    private By fillingsTab = By.xpath("//span[text()='Начинки']");
    private By activeTab =
            By.xpath("//div[contains(@class,'tab_tab_type_current')]/span");


    // МЕТОДЫ

    @Step("Открыть главную страницу")
    public void openPage() {
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @Step("Нажать кнопку 'Войти в аккаунт'")
    public void clickLoginAccountButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(loginAccountButton))
                .click();
    }

    @Step("Нажать кнопку 'Личный кабинет'")
    public void clickMyProfileBtn() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(myProfileBtn))
                .click();
    }


    public boolean isOrderButtonDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderButton));
        return driver.findElement(orderButton).isDisplayed();
    }

    @Step("Нажать вкладку 'Булки'")
    public void clickBunsTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(bunsTab));
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", driver.findElement(bunsTab));
    }

    @Step("Нажать вкладку 'Соусы'")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click(); }

    @Step("Нажать вкладку 'Начинки'")
    public void clickFillingsTab() { driver.findElement(fillingsTab).click(); }

    public String getActiveTabText() { return driver.findElement(activeTab).getText(); }

    @Step("Дождаться активной вкладки: {text}")
    public void waitActiveTabText(String text) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.textToBe(activeTab, text));
    }

}

