package com.api.tests;

import io.restassured.http.ContentType;
import org.example.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostObjectTest extends BaseTest {

    @Test
    public void createObject() {
        String requestBody = """
                {
                  "name": "Apple MacBook Pro 16",
                  "data": {
                    "year": 2019,
                    "price": 1849.99,
                    "CPU model": "Intel Core i9",
                    "Hard disk size": "1 TB"
                  }
                }
                """;

        given().contentType(ContentType.JSON).body(requestBody).when().post("/objects").then().statusCode(200).body("name", equalTo("Apple MacBook Pro 16"))
                .body("data.price", equalTo(1849.99f))
                .body("id", notNullValue());
        ;
    }
}
