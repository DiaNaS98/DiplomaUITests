package ru.practicum.ui.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogInPage {
    private WebDriver driver;
    private final WebDriverWait wait;
    private final By email = By.xpath("//label[text()='Email']/../input");
    private final By password = By.xpath("//label[text()='Пароль']/../input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerButton = By.linkText("Зарегистрироваться");
    private final By resetPasswordButton = By.linkText("Восстановить пароль");
    private final By logInHeader = By.xpath("//h2[text()='Вход']");

    public LogInPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));}

    @Step("Wait until LogIn page opened")
    public void waitUntilLogInPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logInHeader));
    }

    @Step("Open LogIn page")
    public void openSite() {
        driver.get("https://stellarburgers.education-services.ru/login");
        waitUntilLogInPageOpened();
    }

    @Step("Fill in email address of user")
    public void enterEmail(String userEmail) {
        driver.findElement(email).click();
        driver.findElement(email).sendKeys(userEmail);
    }

    @Step("Fill in users password")
    public void enterPassword(String userPassword) {
        driver.findElement(password).click();
        driver.findElement(password).sendKeys(userPassword);
    }

    @Step("Click log in button")
    public void clickLoginButton() {driver.findElement(loginButton).click();}

    @Step("Click register button")
    public void clickRegisterButton() {driver.findElement(registerButton).click();}

    @Step("Click reset password button")
    public void clickResetPasswordButton() {driver.findElement(resetPasswordButton).click();}

    @Step("Get URL of a current page")
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    @Step("Wait redirect from log in page")
    public void waitRedirectFromLOgInPage() {
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }
}
