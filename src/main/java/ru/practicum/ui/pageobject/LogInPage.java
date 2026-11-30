package ru.practicum.ui.pageobject;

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

    public void waitUntilLogInPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logInHeader));
    }

    public void openSite() {
        driver.get("https://stellarburgers.education-services.ru/login");
        waitUntilLogInPageOpened();
    }

    public void enterEmail(String userEmail) {
        driver.findElement(email).click();
        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterPassword(String userPassword) {
        driver.findElement(password).click();
        driver.findElement(password).sendKeys(userPassword);
    }

    public void clickLoginButton() {driver.findElement(loginButton).click();}

    public void clickRegisterButton() {driver.findElement(registerButton).click();}

    public void clickResetPasswordButton() {driver.findElement(resetPasswordButton).click();}

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public void waitRedirectFromLOgInPage() {
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }
}
