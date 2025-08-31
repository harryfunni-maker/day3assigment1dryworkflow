package utils;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import io.restassured.response.Response;

public class ApiClient {
    private static final String BASE_URL = "https://restful-booker.herokuapp.com";

    public Response post(String endpoint, Object body) {
        return given().contentType(JSON).body(body).post(BASE_URL + endpoint);
    }

    public Response get(String endpoint) {
        return given().get(BASE_URL + endpoint);
    }

    public Response put(String endpoint, Object body, String token) {
        return given().contentType(JSON).cookie("token", token).body(body).put(BASE_URL + endpoint);
    }

    public Response delete(String endpoint, String token) {
        return given().cookie("token", token).delete(BASE_URL + endpoint);
    }
}
