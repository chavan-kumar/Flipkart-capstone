package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigationPage {

    WebDriver driver;
    WebDriverWait wait;

    public NavigationPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ================= LOCATORS =================

    // Hover element (yellow Flipkart button)
    By flipkartHover = By.xpath("//a[@title='Browse Flipkart categories']");

    // Dropdown Home option (unique text inside dropdown)
    By flipkartHomeOption =
            By.xpath("//div[normalize-space()='A one-stop Shopping']/parent::div");

    By groceryOption = By.xpath("//a[contains(@href,'grocery-supermart-store')]");
    By electronics = By.xpath("//div[normalize-space()='Electronics']");
    By cartOption = By.xpath("//span[normalize-space()='Cart']");

    // ================= ACTION METHODS =================

    public void clickElectronics() {
        wait.until(ExpectedConditions.elementToBeClickable(electronics)).click();
    }

    public void openFlipkartDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(flipkartHover)).click();
    }

    public void clickGrocery() {
        wait.until(ExpectedConditions.elementToBeClickable(groceryOption)).click();
    }

    // 🔥 Proper Hover + Click Home Implementation
    public void clickHomeLogo() {

        Actions actions = new Actions(driver);

        // Step 1: Hover over yellow Flipkart button
        WebElement hover = wait.until(
                ExpectedConditions.visibilityOfElementLocated(flipkartHover)
        );
        actions.moveToElement(hover).perform();

        // Step 2: Wait for dropdown option to appear
        WebElement homeOption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(flipkartHomeOption)
        );

        // Step 3: Use JS click (stable for modern UI)
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", homeOption);
    }

    public void clickCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartOption)).click();
    }

    // ================= VALIDATION METHODS =================

    public boolean isOnElectronicsPage() {
        return driver.getCurrentUrl().toLowerCase().contains("electronics");
    }

    public boolean isOnGroceryPage() {
        return driver.getCurrentUrl().toLowerCase().contains("grocery");
    }

    public boolean isOnCartPage() {
        return driver.getCurrentUrl().toLowerCase().contains("viewcart");
    }

    public boolean isOnHomePage() {
        return driver.getCurrentUrl().contains("flipkart.com")
                && !driver.getCurrentUrl().contains("electronics")
                && !driver.getCurrentUrl().contains("grocery")
                && !driver.getCurrentUrl().contains("viewcart");
    }
}
