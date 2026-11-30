import ru.practicum.ui.pageobject.DriverFactory;
import ru.practicum.ui.pageobject.MainPage;
import io.qameta.allure.Description;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;

public class SectionsTests {

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Test
    @Description("Check if section Соусы is displayed")
    public void selectSousesSectionTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.selectSousesSection();

        assertTrue(mainPage.isSousesSectionSelected());
    }

    @Test
    @Description("Check if section Начинки is displayed")
    public void selectFillingsSectionTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.selectFillingsSection();

        assertTrue(mainPage.isFillingsSectionSelected());
    }

    @Test
    @Description("Check if section Булки is displayed")
    public void selectBunsSectionTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.selectFillingsSection();
        mainPage.selectBunsSection();

        assertTrue(mainPage.isBunsSectionSelected());
    }

}
