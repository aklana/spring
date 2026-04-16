package ru.Maria.Nau_Java.controller;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ReportControllerRestAssuredTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @Test
    void createReport_200_andIdAndMessage() {
        given()
                .when()
                .post("/api/reports")
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("message", equalTo("Отчет не готов"));
    }

    @Test
    void getReport_Content_orNotReady() {

        Integer id =
                given()
                        .when()
                        .post("/api/reports")
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("id");

        given()
                .when()
                .get("/api/reports/{id}", id)
                .then()
                .statusCode(200)
                .body(anyOf(
                        containsString("Отчет не готов"),
                        containsString("<html>")
                ));
    }

    @Test
    void getReport_ReportNotExists() {

        given()
                .when()
                .get("/api/reports/{id}", 999999)
                .then()
                .statusCode(500) // у тебя сейчас RuntimeException → 500
                .body(containsString("Такого отчета нет"));
    }

    @Test
    void getReport_NegativeId() {

        given()
                .when()
                .get("/api/reports/{id}", -1)
                .then()
                .statusCode(500);
    }

    @Test
    void createReport_multipleTimes() {

        Integer id1 =
                given()
                        .when()
                        .post("/api/reports")
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("id");

        Integer id2 =
                given()
                        .when()
                        .post("/api/reports")
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("id");

        org.junit.jupiter.api.Assertions.assertNotEquals(id1, id2);
    }
}