package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    private By addToCartBtn = By.xpath("//*[text()='Add to cart']");
    private By goToCartBtn = By.xpath("//*[text()='Go to cart']");
    private By quantityInput = By.xpath("//div[contains(@class,'xVr3UP')]//input");
    private By increaseQty = By.xpath("//button[text()='+']");
    private By decreaseQty = By.xpath("//button[text()='–']");
    private By removeBtn = By.xpath("(//*[text()='Remove'])[1]");
    private By confirmRemoveBtn = By.xpath("(//*[text()='Remove'])[2]");
    private By emptyCartMsg = By.xpath("//*[contains(text(),'cart is empty')]");

    // Add to Cart
    public void clickAddToCart() {
        try {
            try {
                driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
            } catch (Exception ignored) {}

            WebElement addBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(addToCartBtn)
            );

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", addBtn);

            Thread.sleep(2000);

            WebElement goCart = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(goToCartBtn)
            );

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", goCart);

            wait.until(ExpectedConditions.urlContains("cart"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Validations
    public boolean isCartPageDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("cart"));
            return driver.getCurrentUrl().contains("cart");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCartCountVisible() {
        try {
            WebElement qty = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(quantityInput)
            );
            int value = Integer.parseInt(qty.getAttribute("value"));
            return value >= 1;
        } catch (Exception e) {
            return false;
        }
    }

    // Quantity Actions
    public void increaseQuantity() {
        try {
            WebElement plus = wait.until(
                    ExpectedConditions.elementToBeClickable(increaseQty)
            );
            plus.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void decreaseQuantity() {
        try {
            WebElement minus = wait.until(
                    ExpectedConditions.elementToBeClickable(decreaseQty)
            );
            minus.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Remove Product
    public void removeProduct() {
        try {
            By removeBtnDynamic = By.xpath("//div[contains(@class,'n3hNJP') and text()='Remove']");
            WebElement remove = wait.until(
                    ExpectedConditions.elementToBeClickable(removeBtnDynamic)
            );

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", remove);

            By confirmRemove = By.xpath("//div[contains(@class,'n3hNJP') and text()='Remove']");
            WebElement confirm = wait.until(
                    ExpectedConditions.elementToBeClickable(confirmRemove)
            );

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", confirm);

            wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOf(remove),
                    ExpectedConditions.visibilityOfElementLocated(emptyCartMsg)
            ));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Empty Cart Validation
    public boolean isCartEmpty() {
        try {
            By emptyMsg = By.xpath("//*[contains(text(),'Missing Cart')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(emptyMsg));
            return driver.findElement(emptyMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
