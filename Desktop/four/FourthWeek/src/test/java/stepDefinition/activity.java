package stepDefinition;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class activity {

    Response response;
    static int id;

    @Given("Base URI is set for activity")
    public void setbaseUri() {
        RestAssured.baseURI = "https://fakerestapi.azurewebsites.net";
    }

    @When("I send a POST request to create a activity")
    public void createAActivity() {

        String body = "{\n"
                + "  \"id\": 12,\n"
                + "  \"title\": \"shadows\",\n"
                + "  \"dueDate\": \"2026-03-24T07:38:27.545Z\",\n"
                + "  \"completed\": true\n"
                + "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/v1/Activities");

        System.out.println("Activity ID: " + id);
    }

    @When("I send a GET request to fetch a activity")
    public void getAActivity() {
        response = given()
                .when()
                .get("/api/v1/Activities/2");
    }

    @When("I send a PUT request to update a activity")
    public void updateAActivity() {

        String body = "{\n"
                + "  \"id\": " + id+ ",\n"
                + "  \"title\": \"bones\",\n"
                + "  \"dueDate\": \"2026-03-24T07:38:27.545Z\",\n"
                + "  \"completed\": true\n"
                + "}";

        response = given()
                .contentType(ContentType.JSON).pathParam("id", 12)
                .body(body)
                .when()
                .put("/api/v1/Activities/{id}");
    }

    @When("I send a DELETE request to delete a activity")
    public void deleteAActivity() {
        response = given()
                .when()
                .delete("/api/v1/Activities/2");
    }

    @Then("validate the status code {int}")
    public void verifying(int statuscode) {
        response.then().statusCode(statuscode);
    }
}