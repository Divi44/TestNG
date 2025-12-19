package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario3 extends BaseTest {

    @Test(timeOut = 20000)
    public void validateJavascriptAlert() {
        // Click "Javascript Alerts"
        driver.findElement(By.partialLinkText("Javascript Alerts")).click();
        // Click the "Click Me" button (uses CSS selector by attribute)
        driver.findElement(By.cssSelector("button[onclick='myAlertFunction()']")).click();

        // Switch to alert, validate message, and accept
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        Assert.assertEquals(alertText, "I am an alert box!", "Alert text does not match!");
        alert.accept();
    }
}