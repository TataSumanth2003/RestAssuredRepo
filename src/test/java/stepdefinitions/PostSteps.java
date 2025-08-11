package stepdefinitions;

import java.io.FileNotFoundException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.RestAssuredUtilities;
import utilities.ValidationUtilities;

public class PostSteps {

    RestAssuredUtilities util = new RestAssuredUtilities();
    ValidationUtilities valUtil = new ValidationUtilities();

    @Given("Enter the baseuri and post request")
    public void enter_the_baseuri_and_postrequest() throws FileNotFoundException {
        util.postRequest();
    }

    @When("validate the post response")
    public void validate_the_response() throws FileNotFoundException {
        valUtil.statusCodeValidation();
    }

    @Then("log the results of post")
    public void log_the_results() {
        System.out.println("logging results");
    }
}