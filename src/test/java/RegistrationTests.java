import ru.practicum.ui.pageobject.DriverFactory;
import ru.practicum.ui.pageobject.RegistrationPage;
import io.qameta.allure.Description;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import static org.junit.Assert.assertEquals;

public class RegistrationTests {
    public static final String NAME = "Иван";
    public static final String PASSWORD = "кукареку12";
    public static final String INCORRECT_PASSWORD = "q12";
    public static final boolean EXPECTED_LOGIN_PAGE_OPENED = true;

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Test
    @Description("Successful registration")
    public void successfulRegistrationTest() {
        WebDriver driver = factory.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openSite();
        String email = "example" + System.currentTimeMillis() + "@example.com";
        registrationPage.enterName(NAME);
        registrationPage.enterEmail(email);
        registrationPage.enterPassword(PASSWORD);
        registrationPage.clickRegisterButton();

        boolean loginPageOpenedAfterRegistration = registrationPage.isLoginPageOpened();
        assertEquals(EXPECTED_LOGIN_PAGE_OPENED, loginPageOpenedAfterRegistration);

    }

    @Test
    @Description("Receiving an error when password is invalid")
    public void receiveErrorWhenPasswordIsInvalidTest() {
        WebDriver driver = factory.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openSite();
        String email = "example" + System.currentTimeMillis() + "@example.com";
        registrationPage.enterName(NAME);
        registrationPage.enterEmail(email);
        registrationPage.enterPassword(INCORRECT_PASSWORD);
        registrationPage.clickRegisterButton();

        boolean errorDisplayed = registrationPage.isIncorrectPasswordErrorDisplayed();
        assertEquals(true, errorDisplayed);
    }

}
