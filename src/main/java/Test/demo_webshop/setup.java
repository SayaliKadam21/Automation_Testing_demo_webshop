package Test.demo_webshop;

import org.openqa.selenium.chrome.ChromeDriver;

public class setup {

    static ChromeDriver driver;

    static void launch() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");
    }
}