package ru.practicum.ui.pageobject;

import io.qameta.allure.Step;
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

    @Step("Open main page")
    public void openSite() {
        driver.get("https://stellarburgers.education-services.ru/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ingredientsSection));
    }

    @Step("Click personal account button")
    public void clickPersonalAccountButton() {driver.findElement(personalAccountButton).click();}

    @Step("Click log in button")
    public void clickLogInButton () {driver.findElement(logInButton).click();}

    @Step("Select Buns section")
    public void selectBunsSection() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bunsSection));
        driver.findElement(bunsSection).click();}

    @Step("Select Souses section")
    public void selectSousesSection() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(sousesSection));
        driver.findElement(sousesSection).click();}

    @Step("Select Fillings section")
    public void selectFillingsSection() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsSection));
        driver.findElement(fillingsSection).click();}

    @Step("Check if Buns section is displayed")
    public boolean isBunsSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bunsHeader)).isDisplayed();
    }

    @Step("Check if Souses section is displayed")
    public boolean isSousesSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(sousesHeader)).isDisplayed();
    }

    @Step("Check if Fillings section is displayed")
    public boolean isFillingsSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsHeader)).isDisplayed();
    }

    @Step("Get text from Buns section header")
    public String getBunsSectionHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bunsHeader)).getText();
    }

    @Step("Get text from Souses section header")
    public String getSousesSectionHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(sousesHeader)).getText();
    }

    @Step("Get text from Fillings section header")
    public String getFillingsSectionHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsHeader)).getText();
    }

}
