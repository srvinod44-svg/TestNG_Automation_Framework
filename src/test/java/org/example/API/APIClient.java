package org.example.API;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.example.utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class APIClient {

    private static final ConfigReader configReader = new ConfigReader();
    private static RequestSpecification getRequestSpecification(){
        return new RequestSpecBuilder()
                .setBaseUri(configReader.getProperties("api.base.url"))
                .setContentType("application/json")
                .build();
    }


    private static RequestSpecification getRequestSpecificationWithHeader(){
        return getRequestSpecification().header("Content-Type", "application/json");
    }

    public static Response get(String resource){
        return  given()
                .spec(getRequestSpecificationWithHeader())
                .when()
                .log().all()
                .get(resource);
    }

    private static Response post(String resource, String body){
        return  given()
                .spec(getRequestSpecificationWithHeader())
                .body(body)
                .when()
                .log().all()
                .post(resource);
    }

    private static Response put(String resource, String body){
        return  given()
                .spec(getRequestSpecificationWithHeader())
                .body(body)
                .when()
                .log().all()
                .put(resource);
    }

    public static Response delete(String resource){
        return  given()
                .spec(getRequestSpecification())
                .when()
                .log().all()
                .delete(resource);
    }
}
