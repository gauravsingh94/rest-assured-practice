package com.api.tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;

public class DeleteObjectTest extends BaseTest {

    @Test
    public void createAndDeleteObject() {
        
        // Step 1: Create a new object
        String requestBody = """
                {
                  "name": "Temp Object for Delete Test",
                  "data": {
                    "year": 2025,
                    "price": 199.99,
                    "CPU model": "Intel Core i5",
                    "Hard disk size": "512 GB"
                  }
                }
                """;

        Response createResponse = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/objects")
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .extract()
                .response();

        String objectId = createResponse.jsonPath().getString("id");

        // Step 2: Delete the newly created object
        given()
                .when()
                .delete("/objects/" + objectId)
                .then()
                .statusCode(200)
                .body("message", containsString("Object with id = " + objectId));
    }

}


