package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario2 extends BaseTest {

    @Test(timeOut = 20000)
    public void singleCheckboxDemoTest() {
        // Different types of locators used as per requirement
        // Navigate to Checkbox Demo
        driver.findElement(By.linkText("Checkbox Demo")).click();
        // Use name locator
        WebElement singleCheckbox = driver.findElement(By.id("isAgeSelected"));
        // Click to select
        singleCheckbox.click();
        // Validate checkbox is selected
        Assert.assertTrue(singleCheckbox.isSelected(), "Checkbox should be selected after click.");
        // Click again to unselect
        singleCheckbox.click();
        // Validate checkbox is unselected
        Assert.assertFalse(singleCheckbox.isSelected(), "Checkbox should be unselected after second click.");
    }
}