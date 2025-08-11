package basics;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class BasicEndPointsClass {

	String placeId; // shared across tests

	@Test(priority = 0)
	public void postRequest() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		Response res = given().log().all()
			.contentType("application/json")
			.body("{\r\n"
				+ " \"location\": {\r\n"
				+ " \"lat\": -38.383494,\r\n"
				+ " \"lng\": 33.427362\r\n"
				+ " },\r\n"
				+ " \"accuracy\": 50,\r\n"
				+ " \"name\": \"Frontline house\",\r\n"
				+ " \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ " \"address\": \"29, side layout, cohen 09\",\r\n"
				+ " \"types\": [\r\n"
				+ " \"shoe park\",\r\n"
				+ " \"shop\"\r\n"
				+ " ],\r\n"
				+ " \"website\": \"http://google.com\",\r\n"
				+ " \"language\": \"French-IN\"\r\n"
				+ "}").queryParam("key", "qaclick123")
			.when().post("maps/api/place/add/json");

		res.then().log().all().statusCode(200);
		JsonPath js = res.jsonPath();
		placeId = js.getString("place_id");
		System.out.println("Created place_id: " + placeId);
	}

	@Test(priority = 1)
	public void getRequest1() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		given().log().all()
			.contentType("application/json")
			.queryParam("key", "qaclick123")
			.queryParam("place_id", placeId)
		.when().get("maps/api/place/get/json")
			.then().log().all()
			.statusCode(200)
			.body("name", equalTo("Frontline house"));
	}

	@Test(priority = 2)
	public void putReuest() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		given().log().all()
			.contentType("application/json")
			.body("{\r\n"
				+ "\"place_id\":\"" + placeId + "\",\r\n"
				+ "\"address\":\"80 winter walk, USA\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}")
			.queryParam("key", "qaclick123")
		.when().put("maps/api/place/update/json")
			.then().log().all()
			.statusCode(200)
			.body("msg", equalTo("Address successfully updated"));
	}

	@Test(priority = 3)
	public void getRequest2() {
		RestAssured.baseURI = "https://rahulshettyacademy.com";

		given().log().all()
			.contentType("application/json")
			.queryParam("key", "qaclick123")
			.queryParam("place_id", placeId)
		.when().get("maps/api/place/get/json")
			.then().log().all()
			.statusCode(200)
			.body("address", equalTo("80 winter walk, USA"));
	}

	@Test(priority = 4)
	public void deleteRequest() {
	    RestAssured.baseURI = "https://rahulshettyacademy.com";

	    given().log().all()
			.contentType("application/json")
			.body("{\r\n"
	            + "    \"place_id\":\"" + placeId + "\"\r\n"
	            + "}").queryParam("key", "qaclick123")
	    .when().delete("maps/api/place/delete/json")
	    .then().log().all()
	    	.statusCode(200)
	    	.body("status", equalTo("OK"));
	}
}
