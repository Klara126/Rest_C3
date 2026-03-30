package library;

import commons.Utils;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
import static library.LibraryPayload.addBookRequestBody;

public class AddBook {

    @Test(dataProvider = "bookData")

    public void addBookRequest(String courseName , String aisle) {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";


        String response = given().log().all()
                .body(addBookRequestBody(courseName, aisle))
                .when().post("Library/Addbook.php")
                .then().assertThat().statusCode(200)
                .log().all().extract().response().asString();

        JsonPath js = Utils.rawToJson(response);

        String bookId = js.getString("ID");
        System.out.println("Book ID : " + bookId);
    }

        @DataProvider(name = "bookData")
        public Object[][] getBookData()
        {
            return new Object[][]{
                    {"Java", "012"},
                    {"Python", "013"},
                    {"C#", "014"},
                    {"JS", "015"}
            };
        }
    }
