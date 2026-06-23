package Practice_Selenium.Automation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.opentelemetry.sdk.common.export.GrpcSender;
import seleniumm.newlocators;

public class standalonetest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		ChromeOptions options = new ChromeOptions();
		Map<String,Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		locatorslogin locatorslogin=new locatorslogin(driver);
		locatorslogin.loginaction("anshika@gmail.com", "Iamking@000");
		List<WebElement>produElements= driver.findElements(By.xpath("//*[@id=\"products\"]/div[1]/div[2]/div/div/div/h5/b"));
		
		WebElement prodElement=produElements.stream().filter
				(product->product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst()
				.orElse(null);
		driver.findElement(By.xpath("//*[@id=\"products\"]/div[1]/div[2]/div[2]/div/div/button[2]")).click();
		

	}

}
