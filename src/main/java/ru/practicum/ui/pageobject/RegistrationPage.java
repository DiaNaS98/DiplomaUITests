package ru.practicum.ui.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {
    private WebDriver driver;
    private final WebDriverWait wait;
    private final By name = By.xpath("//label[text()='Имя']/../input");
    private final By email = By.xpath("//label[text()='Email']/../input");
    private final By password = By.xpath("//label[text()='Пароль']/../input");
    private final By registerButton = By.xpath("//button[text() = 'Зарегистрироваться']");
    private final By logInButton = By.linkText("Войти");
    private final By incorrectPasswordError = By.xpath("//p[text()='Некорректный пароль']");
    private final By logInHeader = By.xpath("//h2[text()='Вход']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));}

    @Step("Open registration page")
    public void openSite() {
        driver.get("https://stellarburgers.education-services.ru/register");
    }

    @Step("Fill in user name")
    public void enterName(String userName) {
        driver.findElement(name).click();
        driver.findElement(name).sendKeys(userName);
    }

    @Step("Fill in email of user")
    public void enterEmail(String userEmail) {
        driver.findElement(email).click();
        driver.findElement(email).sendKeys(userEmail);
    }

    @Step("Fill in password of user")
    public void enterPassword(String userPassword) {
        driver.findElement(password).click();
        driver.findElement(password).sendKeys(userPassword);
    }

    @Step("Click register button")
    public void clickRegisterButton() {driver.findElement(registerButton).click();}

    @Step("Click log in button")
    public void clickLogInButton() {driver.findElement(logInButton).click();}

    @Step("Check if incorrect password error is displayed")
    public boolean isIncorrectPasswordErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incorrectPasswordError)).isDisplayed();
    }

    @Step("Check if log in page is opened")
    public boolean isLoginPageOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logInHeader)).isDisplayed();
    }

}
