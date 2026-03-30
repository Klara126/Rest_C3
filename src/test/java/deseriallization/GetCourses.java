package deseriallization;

import commons.Utils;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetCourses {

    @BeforeMethod
    public void beforeMethod() {
        RestAssured.baseURI = "https://rahulshettyacademy.com";
    }

    @Test
    public void GenerateToken() {
        String response = given().formParams(
                 "client_id:692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
         "client_secret:erZ0WM9g3UtwNRj340YYaK_W",
            "grant_type:client_credentials",
                "scope:trust"
    ).when().post( "oauthapi/oauth2/resourceOwner/token")
                .then().assertThat().statusCode( 200)
                .extract().response().asString();
        JsonPath js = Utils.rawToJson(response);
        String accessToken = js.getString("access_token");

        System.out.println("Access Token : " + accessToken);
    }
}
