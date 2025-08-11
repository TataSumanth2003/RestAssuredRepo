package utilities;

public enum Resource {

    POST("/maps/api/place/add/json"),
    GET("/maps/api/place/get/json"),
    PUT("/maps/api/place/update/json"),
    DELETE("/maps/api/place/delete/json");

    private final String resource;

    Resource(String resource) {
        this.resource = resource;
    }

    public String getResource() {
        return resource;
    }
}