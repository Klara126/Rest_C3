package library;

public class LibraryPayload {
    public static String addBookRequestBody(String courseName , String aisle){
        return "{\n" +
                " \"name\": \"" + courseName + "\",\n" +
                " \"isbn\": \"route\",\n" +
                " \"aisle\": \"" + aisle + "\",\n" +
                " \"author\": \"John Doe\"\n" +
                "}";
    }
}
