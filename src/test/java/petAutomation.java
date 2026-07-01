import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.http.protocol.ResponseServer;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;


import static io.restassured.path.json.JsonPath.given;

public class petAutomation {
    static {
      RestAssured.baseURI="https://petstore.swagger.io/v2/pet/";
    }
    //https://unsplash.com/photos/a-golden-retriever-sitting-on-a-sandy-beach-FTbC150wV8Q
    @Test(description = "create a new pet",enabled = false)
    public void test_createPet(){
        String body= """
                {
                          "id": 4827,
                          "category": {
                            "id": 12,
                            "name": "dogs"
                          },
                          "name": "Buddy",
                          "photoUrls": [
                            "https://unsplash.com/photos/a-golden-retriever-sitting-on-a-sandy-beach-FTbC150wV8Q"
                          ],
                          "tags": [
                            {
                              "id": 101,
                              "name": "friendly"
                            }
                          ],
                          "status": "available"
                        }
                """;
        Response response=given().accept("application/json").contentType("application/json").body(body).when().post("https://petstore.swagger.io/v2/pet").then().extract().response();
        int statusCode=response.getStatusCode();
        Assert.assertEquals(statusCode,200);

        System.out.println(response.asString());

    }
    @Test(description = "getpetStatus")
    public void test_getPetStatus(){
        Response response=given().contentType("application/json").accept("application/json").
                queryParam("status","available")
                .when()
                .get("findByStatus").
                then().extract().response();
        int statusCode=response.getStatusCode();
        Assert.assertEquals(200,statusCode);
        System.out.println(response.asString());


    }
}
