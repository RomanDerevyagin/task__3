import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest extends BaseTest {

    private String email;
    private String password;

    @BeforeEach
    @Step("Запуск браузера")
    void browser() {
        browserStart();
    }

    @Test
    public void authTest() {
        email = "lolik@test.ru";
        password = "12345678";

        AuthPage ap = new AuthPage(driver);
        HomePage hp = new HomePage(driver);

        hp.clickMainButtonAuth();
        ap.clickRegistrButton();
        ap.registrAuth("lol", email, password);

        assertTrue(ap.getEnterText().contains("Вход"));
    }

    @AfterEach
    @Step("Удаление пользователя и закрытие браузера")
    public void teardown() {
        if (email != null) {
            RestAssured.baseURI = "https://stellarburgers.education-services.ru/api";
            Response loginResponse = given()
                    .header("Content-Type", "application/json")
                    .body("{\"email\": \"" + email + "\", \"password\": \"" + password + "\"}")
                    .post("/auth/login");

            String token = loginResponse.jsonPath().getString("accessToken");
            if (token != null) {
                given().header("Authorization", token).delete("/auth/user");
            }
        }
        super.teardown();
    }
}