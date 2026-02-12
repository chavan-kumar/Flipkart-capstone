package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pages.ProductDetailsPage;

public class ProductDetailsSteps {

    private ProductDetailsPage detailsPage = new ProductDetailsPage();

    @When("User clicks on first product")
    public void user_clicks_on_first_product() {
        detailsPage.clickFirstProduct();
    }

    @Then("Product details page should be displayed")
    public void product_details_page_should_be_displayed() {
        Assert.assertTrue(detailsPage.isProductPageLoaded());
    }

    @Then("Product title should be visible")
    public void product_title_should_be_visible() {
        Assert.assertTrue(detailsPage.isTitleVisible());
    }

    @Then("Product price should be visible")
    public void product_price_should_be_visible() {
        Assert.assertTrue(detailsPage.isPriceVisible());
    }

    @Then("Product image should be visible")
    public void product_image_should_be_visible() {
        Assert.assertTrue(detailsPage.isImageVisible());
    }

    @Then("Product description should be visible")
    public void product_description_should_be_visible() {
        Assert.assertTrue(detailsPage.isDescriptionVisible());
    }
}
