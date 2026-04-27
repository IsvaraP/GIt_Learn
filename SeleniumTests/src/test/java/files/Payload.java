package files;

public class Payload {

    public static String AddPlace() {

      return    "{\\n\" +\n" +
                "                        \"  \\\"location\\\": {\\n\" +\n" +
                "                        \"    \\\"lat\\\": -38.383494,\\n\" +\n" +
                "                        \"    \\\"lng\\\": 33.427362\\n\" +\n" +
                "                        \"  },\\n\" +\n" +
                "                        \"  \\\"accuracy\\\": 50,\\n\" +\n" +
                "                        \"  \\\"name\\\": \\\"Frontline house\\\",\\n\" +\n" +
                "                        \"  \\\"phone_number\\\": \\\"(+91) 983 893 3937\\\",\\n\" +\n" +
                "                        \"  \\\"address\\\": \\\"29, side layout, cohen 09\\\",\\n\" +\n" +
                "                        \"  \\\"types\\\": [\\n\" +\n" +
                "                        \"    \\\"shoe park\\\",\\n\" +\n" +
                "                        \"    \\\"shop\\\"\\n\" +\n" +
                "                        \"  ],\\n\" +\n" +
                "                        \"  \\\"website\\\": \\\"http://google.com\\\",\\n\" +\n" +
                "                        \"  \\\"language\\\": \\\"French-IN\\\"\\n\" +\n" +
                "                        \"}\\n";
    }

    public static String mockResponse(){

        return "{\n" +
                "\n" +
                "\"dashboard\": {\n" +
                "\n" +
                "\"purchaseAmount\": 910,\n" +
                "\n" +
                "\"website\": \"rahulshettyacademy.com\"\n" +
                "\n" +
                "},\n" +
                "\n" +
                "\"courses\": [\n" +
                "\n" +
                "{\n" +
                "\n" +
                "\"title\": \"Selenium Python\",\n" +
                "\n" +
                "\"price\": 50,\n" +
                "\n" +
                "\"copies\": 6\n" +
                "\n" +
                "},\n" +
                "\n" +
                "{\n" +
                "\n" +
                "\"title\": \"Cypress\",\n" +
                "\n" +
                "\"price\": 40,\n" +
                "\n" +
                "\"copies\": 4\n" +
                "\n" +
                "},\n" +
                "\n" +
                "{\n" +
                "\n" +
                "\"title\": \"RPA\",\n" +
                "\n" +
                "\"price\": 45,\n" +
                "\n" +
                "\"copies\": 10\n" +
                "\n" +
                "}\n" +
                "\n" +
                "]\n" +
                "\n" +
                "}";

    }


}