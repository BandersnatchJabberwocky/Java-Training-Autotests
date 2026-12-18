package org.helpers;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.http.Header;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.core.IsEqual.equalTo;

/**
 * Класс запросов Yandex Disc API.
 */
public class YandexRequests {

    /**
     * API для авторизации.
     */
    private static final String YD_AUTH = "v1/disk";
    /**
     * OAuth токен для авторизации.
     */
    private static String authToken;

    private YandexRequests() {
    }

    /**
     * Подготовка спецификации запроса.
     *
     * @param oauthToken OAuth токен
     * @param baseUrl    базовый url WordPress
     */
    public static void initRequestSpecification(final String oauthToken,
                                                final String baseUrl) {

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
        requestSpecBuilder
                .setContentType(ContentType.JSON)
                .setBaseUri(baseUrl)
                .setAccept(ContentType.JSON);
        requestSpecification = requestSpecBuilder.build();
        YandexRequests.authToken = oauthToken;
    }

    /**
     * Авторизация с передачей OAuth токена.
     *
     * @param userLogin       ожидаемый логин аккаунта Яндекса
     * @param userDisplayName ожидаемое отображаемое имя аккаунта Яндекса
     */
    public static void authYD(final String userLogin,
                              final String userDisplayName) {
        given()
                .spec(requestSpecification)
                .header(new Header("Authorization", authToken))
                .when()
                .get(YD_AUTH)
                .then()
                .statusCode(200)
                .body("user.login", equalTo(userLogin),
                        "user.display_name", equalTo(userDisplayName));
    }

    /**
     * Авторизация без передачи OAuth токена.
     */
    public static void authYD() {
        given()
                .spec(requestSpecification)
                .when()
                .get(YD_AUTH)
                .then()
                .statusCode(401)
                .body("error", instanceOf(String.class),
                        "description", instanceOf(String.class),
                        "message", instanceOf(String.class));
    }
}
