package stepDefination;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.Signuppage;
import utility.BaseClass;

public class MyStepdefs {

    Signuppage signuppage = new Signuppage(BaseClass.driver);

   @And("user should be able to enter last name")
    public void userShouldBeAbleToEnterLastName(String string) throws InterruptedException {
        signuppage.enterlastname(string);
    }

   @Then("user should be able to enter first name")
    public void userShouldBeAbleToEnterFirstName(String string) throws InterruptedException {
        signuppage.enterfirstname(string);
    }

    @Given("user should be able fill profession")
    public void userShouldBeAbleFillProfession() throws InterruptedException {
        signuppage.enterprofession();
    }

    @Then("user should be able to click on signup button")
    public void userShouldBeAbleToClickOnSignupButton() {
       signuppage.clickbtnSignup();
    }





    @Given("user should be able fill profession field value")
    public void user_should_be_able_fill_profession_field_value() throws InterruptedException {
        signuppage.enterprofession();
    }
    @Then("user should be able to enter first name {string}")
    public void user_should_be_able_to_enter_first_name(String firstName) throws InterruptedException {
        signuppage.enterfirstname(firstName);
    }
    @Then("user should be able to enter last name {string}")
    public void user_should_be_able_to_enter_last_name(String lastName) throws InterruptedException {
        signuppage.enterlastname(lastName);
    }
    @Then("user should be able to click on signup button as of now")
    public void user_should_be_able_to_click_on_signup_button_as_of_now() {
        signuppage.clickbtnSignup();




    }}


