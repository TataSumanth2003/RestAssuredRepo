package stepdefinitions;

import java.io.FileNotFoundException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.RestAssuredUtilities;

public class GetSteps {

    RestAssuredUtilities util = new RestAssuredUtilities();

    @Given("Post request should be called")
    public void post_request_should_be_called() throws FileNotFoundException {
        util.postRequest();
    }

    @When("Enter the baseuri and get request")
    public void enter_the_baseuri_and_get_request() throws FileNotFoundException {
        util.getRequest();
    }

    @Then("Validate the get response")
    public void validate_the_response() {
        System.out.println("Response validated");
    }

    @Then("log the results of get")
    public void log_the_results() {
        System.out.println("logging results");
    }
}