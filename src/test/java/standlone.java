import io.restassured.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class standlone {
    @Test(description = "get data",enabled = false)
    public void test_getData(){
        RestAssured.baseURI="https://api.zippopotam.us/us/";
        Response response=given().when().get("/90210").then().extract().response();

        System.out.println(response.asString());
        String country=response.jsonPath().getString("country");
        System.out.println(country);
    }
    @Test(description = "swagger get api")
    public void test_getForSwagger(){
        Response response=given().
                baseUri("https://petstore.swagger.io/v2/store/inventory").accept("application/json").get().
                then().extract().response();
        String avilable=response.jsonPath().getString("available");
        System.out.println(avilable);
        //System.out.println(response.asString());
    }


}
