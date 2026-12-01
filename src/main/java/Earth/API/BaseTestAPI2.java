package Earth.API;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;

import java.util.Map;


public class BaseTestAPI2 {
    public static String token;
    public static Map<String,String> cookies;
    public static String userId;

    //基础地址
    @BeforeSuite
    public void setUp() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.port = 8080;
        RestAssured.requestSpecification = RestAssured.given()
                .header("User-Agent","Mozilla")
                .contentType("application/json")
                .accept("application/json")
                .log().all();
    }


    public static RequestSpecification auth(){
        RequestSpecification spec = RestAssured.given();
        if(token!=null) spec.header("Authorization","Bearer "+token)
                .header("token",token);
        if(cookies!=null) spec.cookies(cookies);
        return spec;
    }

}
