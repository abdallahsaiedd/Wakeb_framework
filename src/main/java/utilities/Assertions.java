package utilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.testng.Assert;

public class Assertions {

    public static void assertEquals(String actual, String expected){
        Assert.assertEquals(actual, expected);
    }

    public static void assertTrue(boolean condition){
        Assert.assertTrue(condition);
    }

    public static void assertElementDisplayed(WebElement element){
        Assert.assertTrue(element.isDisplayed(), "Element not displayed");
    }

    public static void assertTextEquals(WebElement element, String expected){
        Assert.assertEquals(element.getText(), expected);
    }

    public static void assertUrlContains(WebDriver driver, String expected){
        Assert.assertTrue(driver.getCurrentUrl().contains(expected));
    }

    public static void assertTitleEquals(WebDriver driver, String expected){
        Assert.assertEquals(driver.getTitle(), expected);
    }
}

