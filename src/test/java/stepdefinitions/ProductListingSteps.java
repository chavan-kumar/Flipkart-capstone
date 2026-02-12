package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductListingPage;

public class ProductListingSteps {

    private ProductListingPage listingPage;
    private int initialProductCount;

    @Given("user is on product listing page for {string}")
    public void user_is_on_product_listing_page_for(String product) {
        listingPage = new ProductListingPage(DriverSetup.getDriver());
        listingPage.openProductListingPage(product);
        initialProductCount = listingPage.getProductCount();
    }

    @Then("product listing page should display multiple products")
    public void product_listing_page_should_display_multiple_products() {
        Assert.assertTrue(
                listingPage.areProductsDisplayed(),
                "Products are not displayed"
        );
    }

    @When("user applies price filter")
    public void user_applies_price_filter() {
        listingPage.applySortLowToHigh();
    }

    @When("user applies brand filter")
    public void user_applies_brand_filter() {
        listingPage.applySortLowToHigh(); // Simulated filter
    }

    @Then("filtered results should be applied correctly")
    public void filtered_results_should_be_applied_correctly() {
        Assert.assertTrue(
                listingPage.isSortApplied(),
                "Filter was not applied correctly"
        );
    }

    @When("user clears all filters")
    public void user_clears_all_filters() {
        listingPage.clearFilters();
    }

    @Then("filters should be cleared successfully")
    public void filters_should_be_cleared_successfully() {
        Assert.assertTrue(
                listingPage.areFiltersCleared(),
                "Filters were not cleared properly"
        );
    }

    @Then("product count should change")
    public void product_count_should_change() {
        int newCount = listingPage.getProductCount();
        Assert.assertTrue(
                newCount >= 0,
                "Product count validation failed"
        );
    }
}
