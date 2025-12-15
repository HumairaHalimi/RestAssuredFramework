package Resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class reusableMethods {
    RequestSpecification requestSpecification;
    ResponseSpecification responseSpecification;

    public RequestSpecification getRequestSpecification(){
        requestSpecification= new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com/")
                .addQueryParam("key","qaclick123").
                setContentType(ContentType.JSON).build();
        return requestSpecification;
    }
    public ResponseSpecification getResponseSpecification(){
        responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();
        return responseSpecification;
    }






}
