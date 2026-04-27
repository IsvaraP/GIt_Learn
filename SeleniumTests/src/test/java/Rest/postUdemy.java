package Rest;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;
import files.Payload;


public class postUdemy {

    @Test
    public void Poster_Udemy(){

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        String data =
        given().log().all()
                .queryParam("key","qaclick123")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "  \"location\": {\n" +
                        "    \"lat\": -38.383494,\n" +
                        "    \"lng\": 33.427362\n" +
                        "  },\n" +
                        "  \"accuracy\": 50,\n" +
                        "  \"name\": \"Frontline house\",\n" +
                        "  \"phone_number\": \"(+91) 983 893 3937\",\n" +
                        "  \"address\": \"29, side layout, cohen 09\",\n" +
                        "  \"types\": [\n" +
                        "    \"shoe park\",\n" +
                        "    \"shop\"\n" +
                        "  ],\n" +
                        "  \"website\": \"http://google.com\",\n" +
                        "  \"language\": \"French-IN\"\n" +
                        "}")


                .when()
                .post("/maps/api/place/add/json")


                .then()
                .assertThat().statusCode(200).and()
                .body("scope", equalTo("APP"))
                .body("status", equalTo("OK"))
                .header("Server", equalTo("Apache/2.4.52 (Ubuntu)"))
                .extract().response().asString();

        System.out.println(data);
        JsonPath jsonPath = new JsonPath(data);
        String placeID = jsonPath.getString("place_id");
        System.out.println(placeID);

//        using PUT to alter address

        given().log().all()
                .queryParam("key","qaclick123")
                .queryParam("place_id",placeID)
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "\"place_id\":\""+placeID+"\",\n" +
                        "\"address\":\"39 Dales Garden RSA\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}\n")

                .when()
                .put("/maps/api/place/get/json")
                .then()
                .assertThat().statusCode(200);


//        verifying using GET

        given()
                .queryParam("key","qaclick123")
                .queryParam("place_id",placeID)


                .when()
                .get("/maps/api/place/get/json")

                .then().log().all()
                .assertThat().statusCode(200)
                .body("address", equalTo("29, side layout, cohen 09"));

    }
}
