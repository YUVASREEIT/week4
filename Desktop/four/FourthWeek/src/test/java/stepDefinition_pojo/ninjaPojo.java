package stepDefinition_pojo;

import cucumber.ninja_pojo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ninjaPojo {
	Response res;
	
	
	@Given("base url is set for project")
	public void setURL() {
		RestAssured.baseURI="http://49.249.28.218:8091";
	}
	
	@When("I send POST request with {string} {string} {string} {int}")
	public void post_request(String createdBy,String projectName,String status,int teamSize) {
		
		ninja_pojo obj=new ninja_pojo();
		obj.setCreatedBy(createdBy);
		obj.setProjectName(projectName);
		obj.setStatus(status);
		obj.setTeamSize(teamSize);
		res=RestAssured.given()
				.contentType(ContentType.JSON)
				.body(obj)
				.when().post("/addProject");
		
		
		
	}
	
	@Then("validate status Code as 201 for project")
	public void validate_statusCode() {
		res.then().statusCode(201);
	}
	
}
