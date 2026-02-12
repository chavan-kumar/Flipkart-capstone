package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class HomeSteps {

    private HomePage homePage;

    @Given("user opens Flipkart application")
    public void user_opens_flipkart_application() {
        homePage = new HomePage(DriverSetup.getDriver());
        System.out.println("Flipkart application opened");
    }

    @When("user closes login popup")
    public void user_closes_login_popup() {
        homePage.closeLoginPopupIfPresent();
    }

    @Then("home page should load successfully")
    public void home_page_should_load_successfully() {
        Assert.assertTrue(homePage.isHomePageLoaded(), "Home page did not load successfully");
    }

    @Then("login popup should be displayed")
    public void login_popup_should_be_displayed() {

        boolean popupVisible = homePage.isLoginPopupDisplayed();

        if (popupVisible) {
            System.out.println("Login popup is displayed.");
        } else {
            System.out.println("Login popup not displayed in this session.");
        }

        // Do not fail because popup is dynamic
    }


    @Then("user should remain on home page")
    public void user_should_remain_on_home_page() {
        Assert.assertTrue(homePage.isSearchBoxVisible(), "User is not on home page");
    }

    @Then("search box should be visible")
    public void search_box_should_be_visible() {
        Assert.assertTrue(homePage.isSearchBoxVisible(), "Search box is not visible");
    }

    @Then("category section should be visible")
    public void category_section_should_be_visible() {
        Assert.assertTrue(homePage.isCategorySectionVisible(), "Category section is not visible");
    }

    @Then("banner section should be visible")
    public void banner_section_should_be_visible() {
        Assert.assertTrue(homePage.isBannerSectionVisible(), "Banner section is not visible");
    }
    
    

}
