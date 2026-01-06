package TestNG_projects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class logo_verification {
      WebDriver driver;
      
      @BeforeTest
      
      public void btest() {
    	  driver =  new ChromeDriver();
    	  driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
    	  
      }
      
      @Test
      
      public void dtest() {
    	  
      }
      
      @AfterTest
      
      public void atest() {
    	  
      }
}
