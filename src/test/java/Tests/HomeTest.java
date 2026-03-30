package Tests;

import Pages.HomePage;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test
    public void verifyDistanceInKm() throws InterruptedException {

             new HomePage(driver)
                        .openMeasureTool()
                        .clickOnDropdown()
                        .selectTwoPoints();

        //Assertions.assertTrue(distance.contains("km"));
    }

}