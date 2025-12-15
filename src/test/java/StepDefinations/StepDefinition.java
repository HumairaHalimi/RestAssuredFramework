package StepDefinations;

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
import static io.restassured.RestAssured.requestSpecification;

public class StepDefinition {
    RequestSpecification requestSpecification;

    ResponseSpecification responseSpecification;
    String responseResult;
    JsonPath js;
    AddLocation location1;
    LocationDetails locationDetailsObj;



    @Given("create API request for adding a  location")
    public void create_api_request_for_adding_a_location() {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        location1=new AddLocation();
        locationDetailsObj=new LocationDetails();
        locationDetailsObj.setLat(-38.383494);
        locationDetailsObj.setLng( 33.427362);
        location1.setLocation(locationDetailsObj);
        location1.setAccuracy(50);
        location1.setName("Mohan123456");
        location1.setPhone_number("(+91) 983 893 3937");
        location1.setAddress("Karnataka,Bengaluru");

        List<String> types = new ArrayList<>();
        types.add("shoe park");
        types.add("shop");
        location1.setTypes(types);
        location1.setWebsite("http://google.com");
        location1.setLanguage( "French-IN");
        System.out.println(location1);
        requestSpecification= new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com/")
                .addQueryParam("key","qaclick123").
                setContentType(ContentType.JSON).build();

         responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();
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


}
