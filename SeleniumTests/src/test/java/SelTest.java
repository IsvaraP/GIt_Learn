import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SelTest {

    @Test
void login(){

        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

    System.out.println("Login");
}




    }

