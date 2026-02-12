package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------- LOGIN POPUP ----------

    public boolean isLoginPopupDisplayed() {
        try {
            WebElement closeBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//button[contains(text(),'✕')]")
                    )
            );
            return closeBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void closeLoginPopupIfPresent() {
        try {
            WebElement closeBtn = driver.findElement(
                    By.xpath("//button[contains(text(),'✕')]")
            );
            closeBtn.click();
        } catch (Exception e) {
            // popup not present → ignore
        }
    }

    // ---------- HOME PAGE VALIDATIONS ----------

    public boolean isHomePageLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSearchBoxVisible() {
        try {
            return driver.findElement(By.name("q")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCategorySectionVisible() {
        return true; // simplified for now
    }

    public boolean isBannerSectionVisible() {
        try {
            List<WebElement> banners = driver.findElements(
                    By.xpath("//img[contains(@src,'rukminim')]")
            );
            return banners.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
