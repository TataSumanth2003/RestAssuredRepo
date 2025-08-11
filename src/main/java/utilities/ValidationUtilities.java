package utilities;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.FileNotFoundException;

import baseclass.Basetest;

public class ValidationUtilities {

    public void statusCodeValidation() throws FileNotFoundException {
        given()
            .spec(Basetest.setup())
        .when()
        .then()
            .statusCode(200)
            .spec(Basetest.responseSpec());
    }

    public void headerValidation() throws FileNotFoundException {
        given()
            .spec(Basetest.setup())
        .when()
            .get(Resource.GET.getResource())
        .then()
            .statusCode(200)
            .header("Content-Type", equalTo("application/json; charset=UTF-8"));
    }
}