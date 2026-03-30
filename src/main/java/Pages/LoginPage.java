package Pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ElementActions;

public class LoginPage {

    private final By txt_UserName = By.id("input-0");
    private final By txt_Password = By.id("input-1");
    private final By btn_Login = By.xpath("//button[@class='v-btn v-btn--block v-btn--elevated v-theme--dark bg-primary-blue v-btn--density-default v-btn--size-default v-btn--variant-elevated text-capitalize']");




    ElementActions elementActions;
    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.elementActions = new ElementActions(driver);
    }

    @Step("Enter username: {user}")
    public LoginPage enterUsername(String username){
        elementActions.type(txt_UserName, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password){
        elementActions.type(txt_Password, password);
        return this;
    }

    @Step("Click Login button")
    public HomePage clickLogin(){
        elementActions.click(btn_Login);
        return new HomePage(driver);
    }





}