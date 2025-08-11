package basics;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import payloads.RequestBodyBuilder;

public class RahulSheetyEndPoints {

	RequestBodyBuilder request = new RequestBodyBuilder();
	String placeId; // dynamically extracted

	@Test(priority = 1)
	public void postRequest() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		Response res = given()
				.contentType("application/json")
				.body(request.buildPostBody())
				.queryParam("key", "qaclick123")
				.log().all()
			.when()
				.post("maps/api/place/add/json");

		res.then().statusCode(200).log().all();

		JsonPath js = res.jsonPath();
		placeId = js.getString("place_id");
		System.out.println("Created place_id: " + placeId);
	}

	@Test(priority = 2)
	public void getRequest() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		given()
			.contentType("application/json")
			.queryParam("place_id", placeId)
			.queryParam("key", "qaclick123")
			.log().all()
		.when()
			.get("maps/api/place/get/json")
		.then()
			.statusCode(200)
			.log().all()
			.body("name", equalTo("Frontline house")); // Add more assertions if needed
	}

	@Test(priority = 3)
	public void putRequest() {
		String newAddress = "70 Winter Walk, USA";

		RestAssured.baseURI = "https://rahulshettyacademy.com";

		given()
			.contentType("application/json")
			.queryParam("key", "qaclick123")
			.body(request.buildPutBody(placeId, newAddress))
			.log().all()
		.when()
			.put("maps/api/place/update/json")
		.then()
			.statusCode(200)
			.log().all()
			.body("msg", equalTo("Address successfully updated"));
	}

	@Test(priority = 4)
	public void deleteRequest() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		given()
			.contentType("application/json")
			.body(request.buildDeleteBody(placeId))
			.queryParam("key", "qaclick123")
			.log().all()
		.when()
			.delete("maps/api/place/delete/json")
		.then()
			.statusCode(200)
			.log().all()
			.body("status", equalTo("OK"));
	}

	@Test(priority = 5)
	public void getRequestAfterDelete() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		given()
			.contentType("application/json")
			.queryParam("place_id", placeId)
			.queryParam("key", "qaclick123")
			.log().all()
		.when()
			.get("maps/api/place/get/json")
		.then()
			.statusCode(404) // Expecting 404 as it's deleted
			.log().all()
			.body("msg", equalTo("Get operation failed, looks like place_id  doesn't exists"));
	}
}
