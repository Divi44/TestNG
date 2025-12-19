package tests;

import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.testng.asserts.SoftAssert;

public class TestScenario1 extends BaseTest {

    @Test(timeOut = 20000)
    public void validateHomePageTitleWithSoftAssert() {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        // Wait for all elements to be present in DOM (wait for document.readyState === complete)
        wait.until((ExpectedCondition<Boolean>) wd ->
            ((String) ((org.openqa.selenium.JavascriptExecutor) wd).executeScript("return document.readyState"))
                .equals("complete")
        );

        String actualTitle = driver.getTitle();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(actualTitle, "LambdaTest", "Title does not match expected value (deliberate failure)");
        // Additional statements after the failure
        System.out.println("Continuing after soft assert failure as expected.");

        softAssert.assertAll();
    }
}