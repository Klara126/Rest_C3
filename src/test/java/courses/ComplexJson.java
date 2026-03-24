package courses;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static commons.Utils.rawToJson;
import static org.testng.Assert.assertEquals;
import static payloads.CoursesPayload.getCoursesDetails;

public class ComplexJson {

    @Test
    public void complexJsonTest() {

        JsonPath js = rawToJson(getCoursesDetails());

        // print number of courses
        int courseCount = js.getInt("courses.size()");
        System.out.println("Courses: " + courseCount);
        assertEquals(courseCount, 3, "Course count does not match expected value");

        // print purchase amount
        int purchasesAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println("Purchases: " + purchasesAmount);

        // print first course title
        String expectedCourseTitle = "Selenium Python";
        String firstCourseTitle = js.getString("courses[0].title");
        //System.out.println("first course title: " + firstCourseTitle);
        assertEquals(firstCourseTitle, expectedCourseTitle, "Course title does not match expected value");

        // print all course titles and their respective prices. Loop through courses array
        int totalPrice = 0;
        for(int i=0; i<courseCount; i++)
        {
            String courseTitle = js.getString("courses["+i+"].title");
            int coursePrice = js.getInt("courses["+i+"].price");
            int courseCopies = js.getInt("courses["+i+"].copies");

            System.out.println("Course title is: " + courseTitle + " and price is: " + coursePrice);

            // verify if sum of all the course prices matches with the purchase amount
            totalPrice = totalPrice + (coursePrice * courseCopies);
        }

        System.out.println("Total price is: " + totalPrice);
        assertEquals(totalPrice, purchasesAmount, "Total price does not match purchase amount");

    }
}