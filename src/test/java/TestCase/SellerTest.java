package TestCase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.TestBase;
import Pages.DashPage;
import Pages.LoginPage;

public class SellerTest extends TestBase {
	WebDriver driver;
	LoginPage lbj;
	DashPage dbj;
	 
	@BeforeClass
	public void objinit() {
		lbj= new LoginPage(driver);
		dbj= new DashPage();
		
	}
	@Test (priority=1)
	public void tc001() {
		lbj.Login();
		lbj.Signin("alex@emaple.com", "alex123");  //valiud credentials login
		lbj.Sign();
	}
	@Test (priority=2)
	public void tc002() {  //loading dashboard
		dbj.dashboard();
	}
	@Test (priority=3)
	public void tc003() {
		dbj.dashboard();
		dbj.logout();
	}
	@Test (priority=4)
	public void tc004() {
		lbj.Login();
		lbj.Signin("alex@emaple.com", "alex123");  //invalid credential login
		lbj.Sign();
		lbj.lougout();
	}
	@Test (priority=5)
	public void tc005() {
		lbj.Login();
		lbj.Signin("ax@emaple.com", "alex123");  //invalid credential login
		lbj.Sign();
	
	}
	@Test (priority=6)
	public void tc006() {
		lbj.Login();   //invalid credential login
		lbj.Sign();
}
}
