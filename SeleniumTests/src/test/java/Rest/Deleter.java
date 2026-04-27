package Rest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;

import static io.restassured.RestAssured.given;

public class Deleter {

    @Test
    void deleter(){

        RestAssured.baseURI = "https://reqres.in";

        given()
                .header("x-api-key", "reqres_fa44fccd4cb446cf9e42245f21ada61e")



                .when()
                .delete("/api/users/4")


                .then()
                .assertThat().statusCode(204)
                .log().all();
    }
}
