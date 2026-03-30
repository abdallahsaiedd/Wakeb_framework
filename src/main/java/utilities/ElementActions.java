package utilities;

import org.openqa.selenium.*;

public class ElementActions {

    private WebDriver driver;

    public ElementActions(WebDriver driver){
        this.driver = driver;
    }

    /* ================= CLICK ================= */

    public void click(By locator){
        Waits.waitForClickable(driver, locator).click();
    }

    /* ================= TYPE ================= */

    public void type(By locator, String text){
        WebElement element = Waits.waitForVisible(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    /* ================= GET TEXT ================= */

    public String getText(By locator){
        return Waits.waitForVisible(driver, locator).getText();
    }

    /* ================= IS DISPLAYED ================= */

    public boolean isDisplayed(By locator){
        try {
            return Waits.waitForVisible(driver, locator).isDisplayed();
        } catch (TimeoutException e){
            return false;
        }
    }

    /* ================= GET ATTRIBUTE ================= */

    public String getAttribute(By locator, String attribute){
        return Waits.waitForVisible(driver, locator)
                .getAttribute(attribute);
    }
}