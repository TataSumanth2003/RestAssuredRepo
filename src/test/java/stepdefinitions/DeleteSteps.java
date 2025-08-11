package stepdefinitions;

import java.io.FileNotFoundException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.RestAssuredUtilities;

public class DeleteSteps {

    RestAssuredUtilities util = new RestAssuredUtilities();

    @Given("Call post request before delete")
    public void call_post_request() throws FileNotFoundException {
        util.postRequest();
    }

    @When("Enter the baseuri and delete request")
    public void enter_the_baseuri_and_delete_request() throws FileNotFoundException {
        util.deleteRequest();
    }

    @Then("Validate the delete response")
    public void validate_response() {
        System.out.println("Response validated");
    }

    @Then("log the results of delete")
    public void log_the_result() {
        System.out.println("logging results");
    }
}