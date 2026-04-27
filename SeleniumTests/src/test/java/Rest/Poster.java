package Rest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;

import static io.restassured.RestAssured.given;

public class Poster {

    @Test
    void poster(){

        RestAssured.baseURI = "https://reqres.in";

        given()
                .header("x-api-key", "reqres_fa44fccd4cb446cf9e42245f21ada61e")
                .contentType(ContentType.JSON)   // Specifies you are sending JSON
                .accept(ContentType.JSON)       // Specifies you want JSON back
                .body("{\"email\": \"eve.holt@reqres.in\", \"password\": \"pistol\"}")


                .when()
                .post("/api/register")


                .then()
                .assertThat().statusCode(200).and()
                .body("token", equalTo("QpwL5tke4Pnpja7X4"))



                .log().all();



    }


}
