package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;

public class SearchSteps {

    private SearchPage searchPage;

    @Given("user is on Flipkart home page")
    public void user_is_on_flipkart_home_page() {
        searchPage = new SearchPage(DriverSetup.getDriver());
    }

    @When("user searches for {string}")
    public void user_searches_for(String product) {
        searchPage.searchProduct(product);
    }

    @Then("search input should contain {string}")
    public void search_input_should_contain(String product) {
        Assert.assertTrue(
                searchPage.isSearchInputCorrect(product),
                "Search input does not match expected value"
        );
    }

    @Then("search results page should be displayed")
    public void search_results_page_should_be_displayed() {
        Assert.assertTrue(
                searchPage.isSearchResultsDisplayed(),
                "Search results page not displayed"
        );
    }

    @Then("search results should contain {string}")
    public void search_results_should_contain(String keyword) {
        Assert.assertTrue(
                searchPage.isKeywordPresentInResults(keyword),
                "Search results do not contain keyword"
        );
    }

    @Then("multiple products should be displayed")
    public void multiple_products_should_be_displayed() {
        Assert.assertTrue(
                searchPage.areMultipleProductsDisplayed(),
                "Multiple products not displayed"
        );
    }

    @Then("user should be able to click a product")
    public void user_should_be_able_to_click_a_product() {
        searchPage.selectFirstProduct();
    }
}
