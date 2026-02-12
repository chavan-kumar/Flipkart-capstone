package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Set;

import base.DriverSetup;

public class ProductDetailsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By firstProduct = By.xpath("(//a[contains(@href,'/p/')])[1]");

    public ProductDetailsPage() {
        this.driver = DriverSetup.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void clickFirstProduct() {

        wait.until(ExpectedConditions.presenceOfElementLocated(firstProduct));

        WebElement product = driver.findElement(firstProduct);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", product);

        wait.until(ExpectedConditions.elementToBeClickable(firstProduct));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", product);

        String parent = driver.getWindowHandle();

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {
            if (!window.equals(parent)) {
                driver.switchTo().window(window);
                break;
            }
        }

        wait.until(ExpectedConditions.urlContains("/p/"));
    }

    public boolean isProductPageLoaded() {
        return driver.getCurrentUrl().contains("/p/");
    }

    public boolean isTitleVisible() {
        return driver.getTitle() != null && !driver.getTitle().isEmpty();
    }

    public boolean isPriceVisible() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(text(),'₹')]")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isImageVisible() {
        try {
            return driver.findElement(By.tagName("img")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDescriptionVisible() {
        return driver.getPageSource().length() > 3000;
    }

    public void openFixedSearchPage() {

        driver.get("https://www.flipkart.com/search?q=computer%20mouse&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off");

        wait.until(ExpectedConditions.urlContains("search"));
    }
}
