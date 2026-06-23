package Practice_Selenium.Automation;

import java.security.PublicKey;
import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class locatorslogin extends standalonetest {
	WebDriver driver ;
	

	
	  public locatorslogin(WebDriver driver) {
		// TODO Auto-generated constructor st
	 this.driver=driver;
	}
	    WebElement emailElement= driver.findElement(By.id("userEmail"));
		WebElement passwordelElement= driver.findElement(By.id("userPassword"));
		WebElement loginElement= driver.findElement(By.id("login"));

		public void loginaction( String email,String passwordString ) {
			emailElement.sendKeys(email);
			passwordelElement.sendKeys(passwordString);
			loginElement.click();
		}
}
