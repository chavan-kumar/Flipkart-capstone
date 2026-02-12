package stepdefinitions;

import base.DriverSetup;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CartPage;
import pages.ProductDetailsPage;
import pages.SearchPage;

public class CartSteps {

    private SearchPage searchPage;
    private ProductDetailsPage detailsPage;
    private CartPage cartPage;

    @Given("User adds product {string} to cart")
    public void user_adds_product_to_cart(String keyword) {

        searchPage = new SearchPage(DriverSetup.getDriver());
        detailsPage = new ProductDetailsPage();
        cartPage = new CartPage(DriverSetup.getDriver());

        searchPage.searchProduct(keyword);
        detailsPage.clickFirstProduct();
        cartPage.clickAddToCart();
    }

    @Then("Product should be added to cart successfully")
    public void verify_product_added() {
        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page not displayed"
        );
    }

    @Then("Cart item count should be visible")
    public void verify_cart_count() {
        Assert.assertTrue(
                cartPage.isCartCountVisible(),
                "Cart count not visible"
        );
    }

    @When("User increases product quantity")
    public void increase_qty() {
        cartPage.increaseQuantity();
    }

    @When("User decreases product quantity")
    public void decrease_qty() {
        cartPage.increaseQuantity();
        cartPage.decreaseQuantity();
    }

    @When("User removes product from cart")
    public void remove_product() {
        cartPage.removeProduct();
    }

    @Then("Cart should be empty")
    public void verify_cart_empty() {
        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty"
        );
    }
}
