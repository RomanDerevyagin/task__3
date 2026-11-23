package api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class AuthApi {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";

    private final RequestSpecification spec;

    public AuthApi() {
        this.spec = given().header("Content-Type", "application/json");
    }

    public Response register(String email, String password, String name) {
        String body = String.format(
                "{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}",
                email, password, name);
        return spec.body(body).post(BASE_URL + "/auth/register");
    }

    public Response login(String email, String password) {
        String body = String.format(
                "{\"email\":\"%s\",\"password\":\"%s\"}",
                email, password);
        return spec.body(body).post(BASE_URL + "/auth/login");
    }

    public Response deleteUser(String token) {
        return given()
                .header("Authorization", token)
                .delete(BASE_URL + "/auth/user");
    }

    public String getAccessToken(String email, String password) {
        Response response = login(email, password);
        return response.jsonPath().getString("accessToken");
    }
}