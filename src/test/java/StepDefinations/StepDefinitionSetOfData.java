package StepDefinations;

import Resources.Payloads;
import Resources.reusableMethods;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Assert;
import pojoClasses.AddLocation;
import pojoClasses.LocationDetails;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class StepDefinitionSetOfData {
    RequestSpecification requestSpecification;

    ResponseSpecification responseSpecification;
    String responseResult;
    JsonPath js;
    AddLocation location1;
    LocationDetails locationDetailsObj;
    Payloads payloadObj = new Payloads();
    reusableMethods reusableMethodsObj;




    @Given("create API request for adding a  location")
    public void create_api_request_for_adding_a_location() {
        RestAssured.baseURI="https://rahulshettyacademy.com";

        requestSpecification= reusableMethodsObj.getRequestSpecification();

         responseSpecification = reusableMethodsObj.getResponseSpecification();

    }
    @When("Do  post call with query parameters")
    public void do_post_call_with_query_parameters() {
         responseResult= given().spec(requestSpecification).body(location1)
                .when().post("/maps/api/place/add/json")
                .then().spec(responseSpecification).
                 extract()
                .response().asString();

        System.out.println("Values fetched from response by using jsonpath");
         js = new JsonPath(responseResult);
    }
    @Then("verify status as OK")
    public void verify_status_as_ok() {
        String actualStatus = js.getString("status");
        Assert.assertEquals("Status is not correct in response",actualStatus,"OK" );
    }
    @And("also verify scope as APP")
    public void also_verify_scope_as_app() {
        String actualScope = js.getString("scope");
        Assert.assertEquals("scope  is not correct in response",actualScope, "APP" );
    }
    @Given("create API request with {string} {string} {string} for adding a  location")
    public void create_api_request_with_for_adding_a_location(String name, String phoneNumber, String address) {

    }


}
