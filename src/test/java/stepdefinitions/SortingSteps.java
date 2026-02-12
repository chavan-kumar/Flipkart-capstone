package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SortingPage;

public class SortingSteps {

    private SortingPage sortingPage;

    @When("user sorts products by price low to high")
    public void user_sorts_products_by_price_low_to_high() {
        sortingPage = new SortingPage(DriverSetup.getDriver());
        sortingPage.sortByLowToHigh();
    }

    @When("user sorts products by price high to low")
    public void user_sorts_products_by_price_high_to_low() {
        sortingPage = new SortingPage(DriverSetup.getDriver());
        sortingPage.sortByHighToLow();
    }

    @When("user sorts products by popularity")
    public void user_sorts_products_by_popularity() {
        sortingPage = new SortingPage(DriverSetup.getDriver());
        sortingPage.sortByPopularity();
    }

    @Then("sorting should be applied correctly")
    public void sorting_should_be_applied_correctly() {
        Assert.assertTrue(
                sortingPage.isSortingApplied(),
                "Sorting was not applied correctly"
        );
    }
}
