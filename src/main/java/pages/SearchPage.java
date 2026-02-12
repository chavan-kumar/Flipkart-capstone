package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchBox = By.name("q");
    private By productList = By.cssSelector("div[data-id]");
    private By productTitles = By.cssSelector("div[data-id] a");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // SEARCH
    public void searchProduct(String product) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        WebElement search = driver.findElement(searchBox);
        search.clear();
        search.sendKeys(product);
        search.sendKeys(Keys.ENTER);

        // VERY IMPORTANT
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(@href,'/p/')]")
        ));
    }

    // VALIDATIONS
    public boolean isSearchInputCorrect(String expected) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        String value = driver.findElement(searchBox).getAttribute("value");
        return value.equalsIgnoreCase(expected);
    }

    public boolean isSearchResultsDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
        return driver.findElements(productList).size() > 0;
    }

    public boolean isKeywordPresentInResults(String keyword) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(productList));

        List<WebElement> titles = driver.findElements(productTitles);

        String[] words = keyword.toLowerCase().split(" ");

        for (WebElement title : titles) {

            String text = title.getText().toLowerCase();

            for (String word : words) {
                if (text.contains(word)) {
                    return true;   // if any word matches → pass
                }
            }
        }

        return false;
    }


    public boolean areMultipleProductsDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
        return driver.findElements(productList).size() > 1;
    }

    public void selectFirstProduct() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
        driver.findElements(productList).get(0).click();

        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
    }

    public int getResultCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
        return driver.findElements(productList).size();
    }
}
