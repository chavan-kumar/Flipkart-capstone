package stepdefinitions;

import base.ConfigLoader;
import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtil;

public class Hooks extends DriverSetup {

    @Before
    public void setUp() {
        initializeDriver();
        DriverSetup.getDriver().get(ConfigLoader.get("url"));
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            ScreenshotUtil.captureScreenshot(
                    DriverSetup.getDriver(),
                    scenario.getName()
            );
        }

        quitDriver();
    }
}
