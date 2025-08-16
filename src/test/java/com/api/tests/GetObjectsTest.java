package com.api.tests;

import io.restassured.http.ContentType;
import org.example.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.number.OrderingComparison.greaterThan;

public class GetObjectsTest extends BaseTest {

    @Test
    public void getAllObjects() {
        given().when().get("/objects").then().statusCode(200).contentType(ContentType.JSON).body("size()",greaterThan(0));
    }

    @Test
    public void getObjectsById(){
        given().queryParam("id","3").queryParam("id","5").queryParam("id","10").when().get("/objects").then().statusCode(200).body("id",hasItems("3","5","10"));
    }

    @Test
    public void getSingleObject(){
        given().when().get("/objects/7").then().statusCode(200).body("name", equalTo("Apple MacBook Pro 16"))
                .body("data.year", equalTo(2019));
    }

}
