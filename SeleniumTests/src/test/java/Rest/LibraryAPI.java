package Rest;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LibraryAPI {

    @Test
    void addBook(){

        RestAssured.baseURI = "http://216.10.245.166";


        String response = given()
                .body("{\n" +
                        "\n" +
                        "\"name\":\"Learn Appium Automation with Java\",\n" +
                        "\"isbn\":\"bcdaeaaaw\",\n" +
                        "\"aisle\":\"227\",\n" +
                        "\"author\":\"John foe\"\n" +
                        "}\n")
                .when()
                .post("/Library/Addbook.php")

                .then()
                .assertThat().statusCode(200).and()
                .extract().response().asString();

                JsonPath js = new JsonPath(response);

                String id = js.getString("ID");
                System.out.println(id);
    }

}
