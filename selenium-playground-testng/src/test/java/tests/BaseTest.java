package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    protected WebDriver driver;
    protected String gridURL = "https://hub.lambdatest.com/wd/hub";
    protected String testURL;
    // Set your LambdaTest username and access key here or fetch from environment
    protected String username = "divi4440";
    protected String accessKey = "LT_hgV8RmmliXnwX53r1zMZebLy1SCwpSAfcJN91kr7Xl7FXJL";

    @Parameters({"browser", "version", "platform", "url"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("Chrome") String browser,    // Capital "C" to match LambdaTest
                      @Optional("latest") String version,
                      @Optional("Windows 10") String platform,
                      @Optional("https://www.lambdatest.com/selenium-playground/") String url) throws Exception {
        testURL = url;

        MutableCapabilities capabilities = new MutableCapabilities();
        capabilities.setCapability("browserName", browser);         // "Chrome"
        capabilities.setCapability("browserVersion", version);      // "latest"
        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("platformName", platform);                    // "Windows 10"
        ltOptions.put("build", "LambdaTest Demo Build");
        ltOptions.put("project", "Selenium Playground Demo");
        ltOptions.put("w3c", true);
        ltOptions.put("network", true);
        ltOptions.put("visual", true);
        ltOptions.put("video", true);
        ltOptions.put("console", true);
        ltOptions.put("name", getClass().getSimpleName());
        capabilities.setCapability("LT:Options", ltOptions);

        URL remoteUrl = new URL("https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub");
        driver = new RemoteWebDriver(remoteUrl, capabilities);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(testURL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}