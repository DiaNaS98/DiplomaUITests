package ru.practicum.ui.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ResetPasswordPage {
    private WebDriver driver;
    private final WebDriverWait wait;
    private final By logInButton = By.xpath("//a[text()='Войти']");

    public ResetPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
    }

    public void openSite() {
        driver.get("https://stellarburgers.education-services.ru/forgot-password");
    }

    public void clickLogInButton() {driver.findElement(logInButton).click();}
}
