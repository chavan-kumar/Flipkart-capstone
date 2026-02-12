package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SortingPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public SortingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    private By productCards = By.cssSelector("div[data-id]");
    private By sortLowToHigh = By.xpath("//div[text()='Price -- Low to High']");
    private By sortHighToLow = By.xpath("//div[text()='Price -- High to Low']");
    private By sortPopularity = By.xpath("//div[text()='Popularity']");

    private void safeClick(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", element);

        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
    }

    public void sortByLowToHigh() {
        safeClick(sortLowToHigh);
    }

    public void sortByHighToLow() {
        safeClick(sortHighToLow);
    }

    public void sortByPopularity() {
        safeClick(sortPopularity);
    }

    public boolean isSortingApplied() {
        return driver.findElements(productCards).size() > 0;
    }
}
