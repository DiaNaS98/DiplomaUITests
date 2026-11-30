package ru.practicum.ui.pageobject;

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

    public void openSite() {
        driver.get("https://stellarburgers.education-services.ru/register");
    }

    public void enterName(String userName) {
        driver.findElement(name).click();
        driver.findElement(name).sendKeys(userName);
    }

    public void enterEmail(String userEmail) {
        driver.findElement(email).click();
        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterPassword(String userPassword) {
        driver.findElement(password).click();
        driver.findElement(password).sendKeys(userPassword);
    }

    public void clickRegisterButton() {driver.findElement(registerButton).click();}

    public void clickLogInButton() {driver.findElement(logInButton).click();}

    public boolean isIncorrectPasswordErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incorrectPasswordError)).isDisplayed();
    }

    public boolean isLoginPageOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logInHeader)).isDisplayed();
    }

}
