package stepdefinitions;

import java.io.FileNotFoundException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.RestAssuredUtilities;
import utilities.ValidationUtilities;

public class PutSteps {

    RestAssuredUtilities util = new RestAssuredUtilities();
    ValidationUtilities valUtil = new ValidationUtilities();

    @Given("Call the post request before put")
    public void call_the_post_request() throws FileNotFoundException {
        util.postRequest();
    }

    @When("Enter the baseuri and put request")
    public void enter_the_baseuri_and_put_request() throws FileNotFoundException {
        util.putRequest();
    }

    @Then("Validate the put response")
    public void validate_response() throws FileNotFoundException {
        valUtil.statusCodeValidation();
    }

    @Then("log the results of put")
    public void log_results() {
        System.out.println("logging results");
    }
}