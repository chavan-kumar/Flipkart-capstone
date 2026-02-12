package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListingPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductListingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    private By loginCloseBtn = By.xpath("//button[contains(text(),'✕')]");
    private By productCards = By.cssSelector("div[data-id]");
    private By sortDropdown = By.xpath("//div[contains(text(),'Sort By')]");

    // ================= OPEN PLP =================

    public void openProductListingPage(String product) {
        driver.get("https://www.flipkart.com/");
        closeLoginPopup();
        searchProduct(product);
        waitForProducts();
    }

    private void searchProduct(String product) {
        By searchBox = By.name("q");
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBox).submit();
    }

    // ================= POPUP =================

    private void closeLoginPopup() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginCloseBtn)).click();
        } catch (Exception ignored) {
        }
    }

    // ================= WAIT =================

    public void waitForProducts() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
    }

    // ================= VALIDATIONS =================

    public boolean areProductsDisplayed() {
        List<WebElement> products = driver.findElements(productCards);
        return products.size() > 0;
    }

    // ================= SCROLL =================

    public void scrollPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1500)");
    }

    // ================= FILTER / SORT =================

    public void applySortLowToHigh() {
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.contains("sort=price_asc")) {
            driver.navigate().to(currentUrl + "&sort=price_asc");
        }
        waitForProducts();
    }

    public boolean isSortApplied() {
        return driver.getCurrentUrl().contains("sort=price_asc");
    }

    public void clearFilters() {
        driver.navigate().refresh();
        closeLoginPopup();
        waitForProducts();
    }

    public boolean areFiltersCleared() {
        return !driver.getCurrentUrl().contains("sort=");
    }

    public int getProductCount() {
        waitForProducts();
        return driver.findElements(By.cssSelector("div[data-id]")).size();
    }
}
