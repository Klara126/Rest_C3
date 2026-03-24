package maps;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;
import static payloads.MapsPayloads.*;

public class MapsRequest {

    String newAddress = "70 winter walk, USA";

    @Test
    public void testMapApi() {

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        // Add Place
        String addPlaceResponse = given()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(addPlaceRequestBody())
                .when().post("maps/api/place/add/json")
                .then().assertThat().extract().response().asString();

        System.out.println(addPlaceResponse);

        // Extract place_id from response
        JsonPath js = new JsonPath(addPlaceResponse);
        String placeId = js.getString("place_id");
        System.out.println("Place ID : " + placeId);

        // Update place
        given()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(updatePlaceResponseBody(placeId, newAddress))
                .when().put("maps/api/place/update/json")
                .then().assertThat().statusCode(200)
                .log().all();

        // Get place
        String getPlaceResponse = given()
                .queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)
                .when().get("maps/api/place/get/json")
                .then().assertThat().statusCode(200)
                .extract().response().asString();

        System.out.println(getPlaceResponse);
        js = new JsonPath(getPlaceResponse);
        String actualAddress = js.getString("address");
        assertEquals(actualAddress, newAddress, "Address does not match");

        //delete place (assignment )
        // Delete Place
        String deletePlaceResponse = given()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(deletePlaceRequestBody(placeId))
                .when().delete("maps/api/place/delete/json")
                .then().assertThat().statusCode(200)
                .log().all()
                .extract().response().asString();

        System.out.println(deletePlaceResponse);
    }
}