package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class github {

    Response response;
    String user;
    String username = "Subhasreesubhasree";

    // ✅ SAFE token (from environment)
    String token = System.getenv("GITHUB_TOKEN");

    @Given("Baseuri is set")
    public void tosetbaseuri() {
        RestAssured.baseURI = "https://api.github.com";
    }

    @When("I send post request to create a repo")
    public void post() {

        String body = "{\n" +
                "  \"name\": \"qwe2\",\n" +
                "  \"description\": \"i am a student\"\n" +
                "}";

        response = given()
                .auth().oauth2(token)
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .post("/user/repos");

        user = response.jsonPath().getString("name");
        System.out.println(user);
    }

    @When("I send get request to get a repo")
    public void get() {
        response = given()
                .auth().oauth2(token)
        .when()
                .get("/repos/" + username + "/" + user);
    }

    @When("I send patch request to update a repo")
    public void patch() {

        String body = "{\n" +
                "  \"name\": \"qwe2\",\n" +
                "  \"description\": \"i am a tester\"\n" +
                "}";

        response = given()
                .auth().oauth2(token)
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .patch("/repos/" + username + "/" + user);
    }

    @When("I send delete request to delete a repo")
    public void delete() {
        response = given()
                .auth().oauth2(token)
        .when()
                .delete("/repos/" + username + "/" + user);
    }

    @Then("I validate the statuscode {int}")
    public void statuscode(int statusCode) {
        response.then().statusCode(statusCode);
    }
}