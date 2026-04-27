import net.bytebuddy.build.Plugin;
import org.testng.annotations.Test;

import java.util.Scanner;

public class TC1 {

    @Test(priority = 2)
    void login()
    {
        System.out.println("TC1");
    }

    @Test(priority =1)
    void logout()
    {
        System.out.println("logout TC1");
    }


}
