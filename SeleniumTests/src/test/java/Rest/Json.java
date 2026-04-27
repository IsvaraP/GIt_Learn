package Rest;

import files.Payload;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

public class Json {

    @Test
    void test1(){
        JsonPath js = new JsonPath(Payload.mockResponse());

//            Number of courses
        int Numcourses =js.getInt("courses.size()");
        System.out.println("Number of courses: " + Numcourses);

//        Purchase amount
            int totAmount = js.getInt("dashboard.purchaseAmount");
            System.out.println("Total amount: " + totAmount);

//            print title of first course
            String Title = js.getString("courses[0].title");
            System.out.println("Title: " + Title);

//            print all courses and their prices

            for (int i = 0; i < Numcourses; i++){

               System.out.println(js.getString("courses["+i+"].title"));

                System.out.println(js.getInt("courses["+i+"].price"));


//            print num of copies sold by rpa


            }
    }




}
