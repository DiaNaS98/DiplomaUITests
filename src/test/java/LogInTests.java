import io.qameta.allure.Description;
import io.restassured.response.Response;
import ru.practicum.ui.model.UserModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.practicum.ui.pageobject.*;
import ru.practicum.ui.steps.UserSteps;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.Assert.assertEquals;
import static ru.practicum.ui.steps.UserSteps.createUser;

public class LogInTests extends BaseAPITest {
    private UserModel user;
    private String token;
    public static final String NAME = "Джозеф";
    public static final String PASSWORD = "qwerty1234";
    public static final String EMAIL = "example" + System.currentTimeMillis() + "@example.com";
    public static final String MAIN_PAGE_URL = "https://stellarburgers.education-services.ru/";

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Before
    public void creationOfUserViaAPIForTests() {
        user = new UserModel(EMAIL, PASSWORD, NAME);
        Response createUserResponse = createUser(user)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true))
                .extract().response();
        token = createUserResponse.path("accessToken");
    }

    @Test
    @Description("LogIn via Personal Account button on main page")
    public void logInViaPersonalAccButtonMainPageTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.clickPersonalAccountButton();

        LogInPage logInPage = new LogInPage(driver);
        logInPage.waitUntilLogInPageOpened();
        logInPage.enterEmail(EMAIL);
        logInPage.enterPassword(PASSWORD);
        logInPage.clickLoginButton();
        logInPage.waitRedirectFromLOgInPage();

        assertEquals(MAIN_PAGE_URL, logInPage.getCurrentURL());
    }

    @Test
    @Description("LogIn via Log in to your account button")
    public void logInViaLogInToYourAccountButtonTest() {
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite();
        mainPage.clickLogInButton();

        LogInPage logInPage = new LogInPage(driver);
        logInPage.waitUntilLogInPageOpened();
        logInPage.enterEmail(EMAIL);
        logInPage.enterPassword(PASSWORD);
        logInPage.clickLoginButton();
        logInPage.waitRedirectFromLOgInPage();

        assertEquals(MAIN_PAGE_URL, logInPage.getCurrentURL());
    }

    @Test
    @Description("LogIn via button in a registration form")
    public void logInViaRegistrationFormTest() {
        WebDriver driver = factory.getDriver();

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openSite();
        registrationPage.clickLogInButton();

        LogInPage logInPage = new LogInPage(driver);
        logInPage.waitUntilLogInPageOpened();
        logInPage.enterEmail(EMAIL);
        logInPage.enterPassword(PASSWORD);
        logInPage.clickLoginButton();
        logInPage.waitRedirectFromLOgInPage();

        assertEquals(MAIN_PAGE_URL, logInPage.getCurrentURL());
    }

    @Test
    @Description("LogInVia button on reset password page")
    public void logInViaResetPasswordPage() {
        WebDriver driver = factory.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openSite();
        registrationPage.clickLogInButton();

        LogInPage logInPage = new LogInPage(driver);
        logInPage.waitUntilLogInPageOpened();
        logInPage.clickResetPasswordButton();

        ResetPasswordPage resetPasswordPage = new ResetPasswordPage(driver);
        resetPasswordPage.openSite();
        resetPasswordPage.clickLogInButton();

        logInPage.waitUntilLogInPageOpened();
        logInPage.enterEmail(EMAIL);
        logInPage.enterPassword(PASSWORD);
        logInPage.clickLoginButton();
        logInPage.waitRedirectFromLOgInPage();

        assertEquals(MAIN_PAGE_URL, logInPage.getCurrentURL());
    }

    @After
    public void cleanUp() {
        if (token != null) {
            UserSteps.deleteCreatedUser(token);}
    }
}
