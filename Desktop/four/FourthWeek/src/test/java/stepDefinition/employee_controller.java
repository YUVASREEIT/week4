package stepDefinition;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.*;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class employee_controller {

    Response response;
    static String empId;

    
    @Given("Base URI is set for emp")
    public void set() {
        RestAssured.baseURI = "http://49.249.28.218:8091";
    }

    
    @When("I send POST request with {string}, {string}, {string}, {string}, {int}, {string}, {string}, {string}, {string}")
    public void createEmployee(String designation, String dob, String email, String empName,
                               int experience, String mobileNo, String project, String role, String username) {

        String body = "{\n" +
                "  \"designation\": \"" + designation + "\",\n" +
                "  \"dob\": \"" + dob + "\",\n" +
                "  \"email\": \"" + email + "\",\n" +
                "  \"empName\": \"" + empName + "\",\n" +
                "  \"experience\": " + experience + ",\n" +
                "  \"mobileNo\": \"" + mobileNo + "\",\n" +
                "  \"project\": \"" + project + "\",\n" +
                "  \"role\": \"" + role + "\",\n" +
                "  \"username\": \"" + username + "\"\n" +
                "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/employees");

        // store empId
        empId = response.jsonPath().getString("employeeId");
        System.out.println("Created Employee ID: " + empId);
    }

    
    @When("I send GET request to fetch employee")
    public void getEmployee() {

        response = when()
                .get("/employees/" + empId);

        System.out.println("GET Response:\n" + response.asPrettyString());
    }

    
    @When("I send PUT request with {string}, {string}, {string}, {string}, {int}, {string}, {string}, {string}, {string}")
    public void updateEmployee(String designation, String dob, String email, String empName,
                               int experience, String mobileNo, String project, String role, String username) {

        String body = "{\n" +
                "  \"designation\": \"" + designation + "\",\n" +
                "  \"dob\": \"" + dob + "\",\n" +
                "  \"email\": \"" + email + "\",\n" +
                "  \"empName\": \"" + empName + "\",\n" +
                "  \"experience\": " + experience + ",\n" +
                "  \"mobileNo\": \"" + mobileNo + "\",\n" +
                "  \"project\": \"" + project + "\",\n" +
                "  \"role\": \"" + role + "\",\n" +
                "  \"username\": \"" + username + "\"\n" +
                "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put("/employee/" + empId);

        System.out.println("Updated Employee ID: " + empId);
    }

    
    @When("I send DELETE request to delete employee")
    public void deleteEmployee() {

        response = when()
                .delete("/employee/" + empId);

        System.out.println("Deleted Employee ID: " + empId);
    }

    
    @Then("We validate the status code {int}")
    public void validate_statusCode(int code) {
        response.then().statusCode(code);
    }

    /*
    @Then("We validate the designation as {string}")
    public void validate_designation(String expectedRole) {

        String actualRole = response.jsonPath().getString("role");
        System.out.println("Actual Role: " + actualRole);

        assertEquals(actualRole, expectedRole);
    }*/
}