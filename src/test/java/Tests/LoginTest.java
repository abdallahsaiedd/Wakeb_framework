package Tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.LoginPage;
import utilities.JsonDataReader;


public class LoginTest extends BaseTest {
    private static final String username = JsonDataReader.getValue("loginData.json", "validUser", "username");;
    private static final String password  = JsonDataReader.getValue("loginData.json", "validUser", "password");;

    @Test
    public static HomePage successfulllogin(WebDriver driver){
        HomePage home =
                new LoginPage(driver)
                        .enterUsername(username)
                        .enterPassword(password)
                        .clickLogin();
                        home.isDashboardDisplayed();

        return home;
    }
}
