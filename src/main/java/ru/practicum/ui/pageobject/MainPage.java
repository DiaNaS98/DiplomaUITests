package ru.practicum.ui.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {
    private WebDriver driver;
    private final WebDriverWait wait;
    private final By personalAccountButton = By.xpath("//a[.//p[text()='Личный Кабинет']]");
    private final By logInButton = By.xpath("//button[contains(., 'Войти в аккаунт')]");
    private final By bunsSection = By.xpath("//div[contains(@class, 'tab') and .//span[text()='Булки']]");
    private final By sousesSection = By.xpath("//div[contains(@class, 'tab') and .//span[text()='Соусы']]");
    private final By fillingsSection = By.xpath("//div[contains(@class, 'tab') and .//span[text()='Начинки']]");
    private final By bunsHeader = By.xpath("//h2[text()='Булки']");
    private final By sousesHeader = By.xpath("//h2[text()='Соусы']");
    private final By fillingsHeader = By.xpath("//h2[text()='Начинки']");
    private final By ingredientsSection = By.xpath("//section[contains(@class, 'BurgerIngredients')]");


    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
    }

    public void openSite() {
        driver.get("https://stellarburgers.education-services.ru/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ingredientsSection));
    }

    public void clickPersonalAccountButton() {driver.findElement(personalAccountButton).click();}

    public void clickLogInButton () {driver.findElement(logInButton).click();}

    public void selectBunsSection() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bunsSection));
        driver.findElement(bunsSection).click();}

    public void selectSousesSection() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(sousesSection));
        driver.findElement(sousesSection).click();}

    public void selectFillingsSection() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsSection));
        driver.findElement(fillingsSection).click();}

    public boolean isBunsSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bunsHeader)).isDisplayed();
    }

    public boolean isSousesSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(sousesHeader)).isDisplayed();
    }

    public boolean isFillingsSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsHeader)).isDisplayed();
    }

    public String getBunsSectionHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bunsHeader)).getText();
    }

    public String getSousesSectionHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(sousesHeader)).getText();
    }

    public String getFillingsSectionHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsHeader)).getText();
    }

}
