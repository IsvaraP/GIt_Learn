package Rest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import static org.hamcrest.Matchers.equalTo;

import static io.restassured.RestAssured.given;
import files.resources;

public class Sec_try {
    Properties prop =  new Properties();
    @BeforeTest
    public void dataGetter() throws IOException {

        FileInputStream fis = new FileInputStream("C:\\Automation\\Projects\\Final Selenium Project\\SeleniumTests\\src\\test\\java\\files\\env.properties");
        prop.load(fis);

    }


    @Test
    void getter(){
        RestAssured.baseURI = prop.getProperty("HOST");
        given()
                .header("x-api-key", prop.getProperty("KEY"))

                .when()
                .get(resources.postData())

                .then()

                .assertThat().statusCode(200).and().contentType(ContentType.JSON).and()
                .body("data[1].first_name", equalTo("Janet")).and()
                .body("data[3].last_name", equalTo("Holt")).and()
                .header("server", "cloudflare")

//
                .log().all();
    }





}
