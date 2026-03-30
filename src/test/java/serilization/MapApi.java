package serilization;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import pojo.maps.Location;
import pojo.maps.PlaceDetails;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.internal.collections.Ints.asList;
import static payloads.MapsPayloads.addPlaceRequestBody;

public class MapApi {
    @Test
    public void testMapApi() {

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        PlaceDetails pl = new PlaceDetails();
        Location l = new Location();


        pl.setAccuracy(50);
        pl.setAddress("29, side layout, cohen 09");
        pl.setLanguage("Freanch");
        pl.setName("Frontline house");
        pl.setPhoneNumber("0122243567");
        pl.setWebsite("https://google.com");
        l.setLat(-38.383494);
        l.setLng(33.477362);
        pl.setLocation(l);


        // Add Place
        String addPlaceResponse = given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(pl)
                .when().post("maps/api/place/add/json")
                .then().assertThat().extract().response().asString();

        System.out.println(addPlaceResponse);


    }

}
