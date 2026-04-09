package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class ninja_hrm {
Response response;
String projectId;
@Given("Base URI is set for ninja")
public void setBaseUri() {
	RestAssured.baseURI="http://49.249.28.218:8091";
}

@When("I send POST request to create a project")
public void createAProject() {
	String body="{\"createdBy\":\"Subha\",\"projectName\":\"demo1\",\"status\":\"Created\",\"teamSize\":0}";
	response=given()
			.contentType(ContentType.JSON)
			.body(body)
			.when()
			.post("/addProject");
	projectId=response.jsonPath().getString("projectId");
	System.out.println(projectId);
}


@When("I send GET request to fetch a project")
public void getAProject() {
	response=given()	
			.when()
			.get("/project/"+projectId);
}


@When("I send PUT request to update a project")
public void updateAProject() {
	String body="{\"createdBy\":\"Subha\",\"projectName\":\"demo_project2\",\"status\":\"Created\",\"teamSize\":0}";
	response=given()
			.contentType(ContentType.JSON)
			.body(body)
			.when()
			.put("/project/"+projectId);
}


@When("I send DELETE request to delete a project")
public void deleteAProject() {
	response=given()	
			.when()
			.delete("/project/"+projectId);
}

@Then("validating status code {int}")
public void validator(int statusCode) {
	response.then().statusCode(statusCode);
}

}
