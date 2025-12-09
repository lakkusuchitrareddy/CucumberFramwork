package stepDefination;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LandingPage;
import utility.BaseClass;

public class StepDef {
    LandingPage landingPage = new LandingPage(BaseClass.driver);

    @Given("user should be able to click on login button")
    public void user_should_be_able_to_click_on_login_button() {
        landingPage.clickonlogin();
    }
    @When("user navigates to login page click on sign up button")
    public void user_navigates_to_login_page_click_on_sign_up_button() {
        landingPage.signup();
    }
    @Then("user should be able to click on tester button")
    public void user_should_be_able_to_click_on_tester_button() throws InterruptedException {
        landingPage.clickontester();
    }

}


