package stepdefinitions;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CommonSteps extends DriverSetup {

    // Existing Step (used in other modules)
    @Given("User launches Flipkart application")
    public void user_launches_flipkart_application() {

        initializeDriver();
        WebDriver driver = DriverSetup.getDriver();
        driver.get("https://www.flipkart.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("flipkart"));
    }

    // ✅ New Step for Navigation.feature
    @Given("User is on Flipkart home page")
    public void user_is_on_flipkart_home_page() {

        initializeDriver();
        WebDriver driver = DriverSetup.getDriver();
        driver.get("https://www.flipkart.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("flipkart"));
    }

    @And("User closes login popup if present")
    public void user_closes_login_popup_if_present() {

        WebDriver driver = DriverSetup.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {

            By oldPopup = By.xpath("//button[contains(text(),'✕')]");

            if (driver.findElements(oldPopup).size() > 0) {
                WebElement close = wait.until(
                        ExpectedConditions.elementToBeClickable(oldPopup)
                );
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", close);
                return;
            }

            By newPopup = By.xpath("//span[@role='button' and text()='✕']");

            if (driver.findElements(newPopup).size() > 0) {
                WebElement close = wait.until(
                        ExpectedConditions.elementToBeClickable(newPopup)
                );
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", close);
                return;
            }

        } catch (Exception e) {
            System.out.println("Login popup not present");
        }
    }
}
