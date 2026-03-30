package Pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.ElementActions;
import utilities.Waits;

public class HomePage {


    private final By msg_SuccessfullyLogin = By.xpath("//div[@aria-live='polite']");
    private final By btn_ruller = By.xpath("//button[@class='v-btn v-btn--elevated v-btn--icon v-theme--dark bg-black v-btn--density-default rounded-md v-btn--size-small v-btn--variant-elevated text-capitalize']");
    private final By dd_Unit_of_measurement = By.xpath("//div[@role='combobox']");
    private final By btn_km_Unit = By.xpath("//span[normalize-space()='km']");
    //div[@class='maplibregl-popup-content']
   // private final By Map = By.xpath("//canvas[@aria-label='Map']");
    private final By Map = By.xpath("//canvas[@aria-label='Map']");


    WebDriver driver;
    ElementActions elementActions;


    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.elementActions = new ElementActions(driver);
    }


    public void isDashboardDisplayed() {
        driver.findElement(msg_SuccessfullyLogin).isDisplayed();
    }

    @Step("Click Ruler button")
    public HomePage openMeasureTool(){
        elementActions.click(btn_ruller);
        return this;
    }
    public HomePage clickOnDropdown(){

        elementActions.click(dd_Unit_of_measurement);
        return this;
    }
    public HomePage selectDistanceInKm(){

        elementActions.click(btn_km_Unit);
        return this;
    }

    public HomePage clickOnMap(int xOffset , int yOffset){

        WebElement map = driver.findElement(Map);

        Actions actions = new Actions(driver);

        actions
                .moveToElement(map , xOffset , yOffset)
                .click()
                .perform();

        return this;
    }

    public HomePage selectTwoPoints() throws InterruptedException {

        Thread.sleep(5000);
        Waits.waitForVisible(driver, Map);
        clickOnMap(200,200);
        clickOnMap(400,300);

        return this;
    }
//
//    public HomePage selectDistanceInMeter(){
//
//        meterOption.click();
//        return this;
//    }


}