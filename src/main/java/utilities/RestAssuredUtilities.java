package utilities;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;

import baseclass.Basetest;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import payloads.RequestBodyBuilder;

public class RestAssuredUtilities {

    RequestBodyBuilder request = new RequestBodyBuilder();
    String placeId;
    PrintStream log;

    public void postRequest() throws FileNotFoundException {
        log = new PrintStream(new File("src/test/resources/logger/postlog.txt"));
        Response response = given(Basetest.setup())
                .filter(RequestLoggingFilter.logRequestTo(log))
                .filter(ResponseLoggingFilter.logResponseTo(log))
                .queryParam("key", "qaclick123")
                .body(request.buildPostBody())
                .when()
                .post(Resource.POST.getResource())
                .then()
                .statusCode(200)
                .extract().response();

        placeId = new JsonPath(response.asString()).getString("place_id");
        System.out.println(placeId);
    }

    public void getRequest() throws FileNotFoundException {
        log = new PrintStream(new File("src/test/resources/logger/getlog.txt"));
        given(Basetest.setup())
                .filter(RequestLoggingFilter.logRequestTo(log))
                .filter(ResponseLoggingFilter.logResponseTo(log))
                .queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)
                .when()
                .get(Resource.GET.getResource())
                .then()
                .statusCode(200);
    }

    public void putRequest() throws FileNotFoundException {
        log = new PrintStream(new File("src/test/resources/logger/putlog.txt"));
        String newAddress = "70 Winter Walk, USA";
        given(Basetest.setup())
                .filter(RequestLoggingFilter.logRequestTo(log))
                .filter(ResponseLoggingFilter.logResponseTo(log))
                .queryParam("key", "qaclick123")
                .body(request.buildPutBody(placeId, newAddress))
                .when()
                .put(Resource.PUT.getResource())
                .then()
                .statusCode(200);
    }

    public void deleteRequest() throws FileNotFoundException {
        log = new PrintStream(new File("src/test/resources/logger/deletelog.txt"));
        given(Basetest.setup())
                .filter(RequestLoggingFilter.logRequestTo(log))
                .filter(ResponseLoggingFilter.logResponseTo(log))
                .queryParam("key", "qaclick123")
                .body(request.buildDeleteBody(placeId))
                .when()
                .post(Resource.DELETE.getResource())
                .then()
                .statusCode(200)
                .body("status", equalTo("OK"));
    }
}