package Test.demo_webshop;

import org.openqa.selenium.By;

public class Registration extends setup {
	 public static void main(String[] args) throws InterruptedException {

	        launch();
	        register();
	        login();
	     
	    }

    static void register() {

       driver.findElement(By.linkText("Register")).click();
       driver.findElement(By.id("gender-female")).click();
       driver.findElement(By.id("FirstName")).sendKeys("Sayali");
       driver.findElement(By.id("LastName")).sendKeys("Kadam");
       driver.findElement(By.id("Email")).sendKeys("sayalik1295@gmail.com");
       driver.findElement(By.id("Password")).sendKeys("123654");
       driver.findElement(By.id("ConfirmPassword")).sendKeys("123654");
       driver.findElement(By.id("register-button")).click();
       
    }
    
    
    static void login() throws InterruptedException {
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("sayalik1295@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("123654");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.linkText("Forgot password?")).click();
		Thread.sleep(1000);
		driver.navigate().back();	
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
    }

   
}