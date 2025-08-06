package com.automation.api;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;

public class ApiHealthCheck {
    @Test
    public void testApiStatus() {
        RestAssured.given()
            .baseUri("https://jsonplaceholder.typicode.com") // Free test API
        .when()
            .get("/todos/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("delectus aut autem"));
    }
}