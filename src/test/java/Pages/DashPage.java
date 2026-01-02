package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashPage {
	WebDriver driver;
	WebDriverWait wait;
	

//locating dashboard elements
	public void dashboard() {
	 wait= new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement dashclk = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div[2]/header/div/div/div[2]/a[1]")));
		dashclk.click();
		WebElement addpdt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div[2]/main/div[3]/button")));
		addpdt.click();
		
	}
	//locating logout button
	 public void logout() {
		 WebElement lgout=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[2]/main/div[3]/button")));
		 lgout.click();
	 }
	 
//locating adding new product button
	    public void clkaddpdt() {
	        WebElement addpdt= wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("/html/body/div/div[2]/main/div[3]/button"))));
	        addpdt.click();
	    }

}