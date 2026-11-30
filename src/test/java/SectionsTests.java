import ru.practicum.ui.pageobject.DriverFactory;
import ru.practicum.ui.pageobject.MainPage;
import io.qameta.allure.Description;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SectionsTests {
    public static final String BUNS_SECTION_NAME = "Булки";
    public static final String SOUSES_SECTION_NAME = "Соусы";
    public static final String FILLINGS_SECTION_NAME = "Начинки";

    @Rule
    public DriverFactory factory = new DriverFactory();


    @Test
    @Description("Check if section Соусы is displayed")
    public void selectSousesSectionTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.selectSousesSection();

        assertEquals(SOUSES_SECTION_NAME, mainPage.getSousesSectionHeaderText());
        assertTrue(mainPage.isSousesSectionDisplayed());
    }

    @Test
    @Description("Check if section Начинки is displayed")
    public void selectFillingsSectionTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.selectFillingsSection();

        assertEquals(FILLINGS_SECTION_NAME, mainPage.getFillingsSectionHeaderText());
        assertTrue(mainPage.isFillingsSectionDisplayed());
    }

    @Test
    @Description("Check if section Булки is displayed")
    public void selectBunsSectionTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.selectFillingsSection();
        mainPage.selectBunsSection();

        assertEquals(BUNS_SECTION_NAME, mainPage.getBunsSectionHeaderText());
        assertTrue(mainPage.isBunsSectionDisplayed());
    }

}
