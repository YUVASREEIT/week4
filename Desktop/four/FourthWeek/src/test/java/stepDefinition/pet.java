package stepDefinition;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import io.cucumber.java.en.*;

public class pet {

    Response response;
    Long petId;

    // BASE URI
    @Given("Base URI is set")
    public void setURI() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    // CREATE PET (POST)
    @When("I send POST request to create a pet")
    public void postReq() {

        String body = "{\n" +
                "  \"id\": 0,\n" +
                "  \"category\": {\n" +
                "    \"id\": 1,\n" +
                "    \"name\": \"dog\"\n" +
                "  },\n" +
                "  \"name\": \"scooby\",\n" +
                "  \"photoUrls\": [\"image1\"],\n" +
                "  \"tags\": [{\"id\": 1,\"name\": \"friendly\"}],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        response = given()
                .contentType("application/json")
                .body(body)
        .when()
                .post("/pet");

        petId = response.jsonPath().getLong("id");
        System.out.println("Created Pet ID: " + petId);
    }

    // GET PET
    @When("I send GET request to fetch pet")
    public void getRequest() {

        response = given()
        .when()
                .get("/pet/" + petId);

        System.out.println(response.asPrettyString());
    }

    // UPDATE PET (PUT)
    @When("I send PUT request to update pet")
    public void updateReq() {

        String body = "{\n" +
                "  \"id\": " + petId + ",\n" +
                "  \"category\": {\n" +
                "    \"id\": 1,\n" +
                "    \"name\": \"dog\"\n" +
                "  },\n" +
                "  \"name\": \"tino\",\n" +
                "  \"photoUrls\": [\"image1\"],\n" +
                "  \"tags\": [{\"id\": 1,\"name\": \"friendly\"}],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        response = given()
                .contentType("application/json")
                .body(body)
        .when()
                .put("/pet");
    }

    // DELETE PET
    @When("I send DELETE request")
    public void deleteRequest() {

        response = given()
        .when()
                .delete("/pet/" + petId);
    }

    // COMMON VALIDATION
    @Then("validate status code {int}")
    public void validateStatusCode(int statusCode) {
        response.then().statusCode(statusCode);
    }
}