package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
WebDriver driver;
WebDriverWait wait ;
//Driver initialization
   public LoginPage(WebDriver driver) {
	   this.driver=driver;
	 
	   
   }
	public void Login() {
		 wait= new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement SgnIn= driver.findElement(By.xpath("/html/body/div/div[2]/header/div/div/div[2]/a[1]"));
		SgnIn.click();
	
	}
	public void Signin(String uname, String pass) {
	//Loacting web elements
		
	WebElement user = driver.findElement(By.xpath("/html/body/div/div[2]/div/div[2]/div/form/div[1]/input"));
	user.sendKeys(uname);
	WebElement passw = driver.findElement(By.xpath("/html/body/div/div[2]/div/div[2]/div/form/div[2]/input"));
	user.sendKeys(pass);
	
	
	
	
	}
	public void Sign() {
		WebElement SuBtn= driver.findElement(By.xpath("/html/body/div/div[2]/div/div[2]/div/form/button"));
		SuBtn.click();
	}


	public void lougout() {
		WebElement LgoutBtn= driver.findElement(By.xpath("/html/body/div/div[2]/div/div[2]/div/form/button"));
		LgoutBtn.click();
	}
}