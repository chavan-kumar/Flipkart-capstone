package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.NavigationPage;

public class NavigationSteps {

    NavigationPage navigationPage;

    private NavigationPage getNavigationPage() {
        return new NavigationPage(DriverSetup.getDriver());
    }

    @When("User clicks on Electronics category")
    public void user_clicks_on_electronics_category() {
        navigationPage = getNavigationPage();
        navigationPage.clickElectronics();
    }

    @Then("User should be navigated to Electronics page")
    public void user_should_be_navigated_to_electronics_page() {
        Assert.assertTrue(navigationPage.isOnElectronicsPage(),
                "Not navigated to Electronics page");
    }

    @When("User clicks on Flipkart dropdown")
    public void user_clicks_on_flipkart_dropdown() {
        navigationPage = getNavigationPage();
        navigationPage.openFlipkartDropdown();
    }

    @When("User clicks on Grocery category")
    public void user_clicks_on_grocery_category() {
        navigationPage.clickGrocery();
    }

    @Then("User should be navigated to Grocery page")
    public void user_should_be_navigated_to_grocery_page() {
        Assert.assertTrue(navigationPage.isOnGroceryPage(),
                "Not navigated to Grocery page");
    }

    @When("User clicks on Flipkart logo")
    public void user_clicks_on_flipkart_logo() {
        navigationPage.clickHomeLogo();
    }

    @Then("User should be navigated to Home page")
    public void user_should_be_navigated_to_home_page() {
        Assert.assertTrue(navigationPage.isOnHomePage(),
                "Not navigated to Home page");
    }

    @When("User clicks on Cart option")
    public void user_clicks_on_cart_option() {
        navigationPage = getNavigationPage();
        navigationPage.clickCart();
    }

    @Then("User should be navigated to Cart page")
    public void user_should_be_navigated_to_cart_page() {
        Assert.assertTrue(navigationPage.isOnCartPage(),
                "Not navigated to Cart page");
    }
}
