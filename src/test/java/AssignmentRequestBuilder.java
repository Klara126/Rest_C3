public class AssignmentRequestBuilder {
    package maps;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static payloads.MapsPayloads.*;

    public class MapsRequest {

        private static final String API_KEY = "qaclick123";
        private static final String BASE_URI = "https://rahulshettyacademy.com";
        private static final String NEW_ADDRESS = "70 winter walk, USA";

        private RequestSpecification requestSpec;
        private ResponseSpecification responseSpec;

        @BeforeClass
        public void setup() {
            RestAssured.baseURI = BASE_URI;

            requestSpec = new RequestSpecBuilder()
                    .addQueryParam("key", API_KEY)
                    .setContentType(ContentType.JSON)
                    .build();

            responseSpec = new ResponseSpecBuilder()
                    .expectStatusCode(200)
                    .build();
        }

        @Test
        public void testMapApi() {

            // Add Place
            String addPlaceResponse = given()
                    .spec(requestSpec)
                    .body(addPlaceRequestBody())
                    .when().post("maps/api/place/add/json")
                    .then().spec(responseSpec)
                    .extract().response().asString();

            String placeId = new JsonPath(addPlaceResponse).getString("place_id");
            System.out.println("Place ID: " + placeId);

            // Update Place
            given()
                    .spec(requestSpec)
                    .body(updatePlaceResponseBody(placeId, NEW_ADDRESS))
                    .when().put("maps/api/place/update/json")
                    .then().spec(responseSpec)
                    .log().all();

            // Get Place & Verify Address
            String getPlaceResponse = given()
                    .spec(requestSpec)
                    .queryParam("place_id", placeId)
                    .when().get("maps/api/place/get/json")
                    .then().spec(responseSpec)
                    .extract().response().asString();

            String actualAddress = new JsonPath(getPlaceResponse).getString("address");
            assertEquals(actualAddress, NEW_ADDRESS, "Address does not match");

            // Delete Place
            String deletePlaceResponse = given()
                    .spec(requestSpec)
                    .body(deletePlaceRequestBody(placeId))
                    .when().delete("maps/api/place/delete/json")
                    .then().spec(responseSpec)
                    .log().all()
                    .extract().response().asString();

            System.out.println(deletePlaceResponse);
        }
    }
}
