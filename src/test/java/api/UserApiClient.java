package api;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UserApiClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private final RequestSpecification spec;

    public UserApiClient() {
        RestAssured.baseURI = BASE_URL;
        this.spec = given()
                .contentType(ContentType.JSON)
                .filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    @Step("Создание пользователя через API: email={email}, name={name}")
    public Response createUser(String email, String password, String name) {
        String requestBody = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}",
                email, password, name);

        return spec
                .body(requestBody)
                .when()
                .post("/api/auth/register");
    }

    @Step("Авторизация пользователя через API: email={email}")
    public Response loginUser(String email, String password) {
        String requestBody = String.format("{\"email\":\"%s\",\"password\":\"%s\"}",
                email, password);

        return spec
                .body(requestBody)
                .when()
                .post("/api/auth/login");
    }

    @Step("Удаление пользователя через API")
    public Response deleteUser(String accessToken) {
        // Удаляем префикс "Bearer " если он есть
        String token = accessToken.replace("Bearer ", "");

        return spec
                .header("Authorization", accessToken)
                .when()
                .delete("/api/auth/user");
    }

    @Step("Выход пользователя из системы через API")
    public Response logoutUser(String refreshToken) {
        String requestBody = String.format("{\"token\":\"%s\"}", refreshToken);

        return spec
                .body(requestBody)
                .when()
                .post("/api/auth/logout");
    }

    @Step("Получение данных пользователя через API")
    public Response getUserData(String accessToken) {
        return spec
                .header("Authorization", accessToken)
                .when()
                .get("/api/auth/user");
    }

    @Step("Извлечение accessToken из ответа")
    public String extractAccessToken(Response response) {
        return response.path("accessToken");
    }

    @Step("Извлечение refreshToken из ответа")
    public String extractRefreshToken(Response response) {
        return response.path("refreshToken");
    }

    @Step("Проверка успешности ответа")
    public boolean isSuccess(Response response) {
        return response.path("success");
    }
}