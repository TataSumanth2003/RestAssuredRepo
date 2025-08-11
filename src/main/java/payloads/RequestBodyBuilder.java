package payloads;

import java.util.Arrays;
import pojoclass.AddPlace;
import pojoclass.Location;

public class RequestBodyBuilder {

    public AddPlace buildPostBody() {
        AddPlace addPlace = new AddPlace();
        addPlace.setAccuracy(50);
        addPlace.setName("Frontline house");
        addPlace.setPhoneNumber("(+91) 983 893 3937");
        addPlace.setAddress("29, side layout, cohen 09");
        addPlace.setWebsite("http://google.com");
        addPlace.setLanguage("French-IN");
        addPlace.setTypes(Arrays.asList("shoe park", "shop"));

        Location loc = new Location();
        loc.setLat(-38.383494);
        loc.setLng(33.427362);
        addPlace.setLocation(loc);

        return addPlace;
    }

    public String buildPutBody(String placeId, String newAddress) {
        return "{\n" +
                "\"place_id\":\"" + placeId + "\",\n" +
                "\"address\":\"" + newAddress + "\",\n" +
                "\"key\":\"qaclick123\"\n" +
                "}";
    }

    public String buildDeleteBody(String placeId) {
        return "{\n" +
                "\"place_id\":\"" + placeId + "\"\n" +
                "}";
    }
}