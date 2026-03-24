package payloads;

public class MapsPayloads {

    public static String addPlaceRequestBody() {
        return "{"
                + "\"location\": {"
                + "\"lat\": -38.383494,"
                + "\"lng\": 33.427362"
                + "},"
                + "\"accuracy\": 50,"
                + "\"name\": \"Frontline house\","
                + "\"phone_number\": \"(+91) 983 893 3937\","
                + "\"address\": \"29, side layout, cohen 09\","
                + "\"types\": [\"shoe park\", \"shop\"],"
                + "\"website\": \"http://google.com\","
                + "\"language\": \"French-IN\""
                + "}";
    }

    public static String updatePlaceResponseBody(String placeId, String newAddress) {
        return "{"
                + "\"place_id\": \"" + placeId + "\","
                + "\"address\": \"" + newAddress + "\","
                + "\"key\": \"qaclick123\""
                + "}";
    }

    public static String deletePlaceRequestBody(String placeId) {
        return "{"
                + "\"place_id\": \"" + placeId + "\","  // place ID to delete
                + "\"key\": \"qaclick123\""              // API authentication key
                + "}";
    }
}
