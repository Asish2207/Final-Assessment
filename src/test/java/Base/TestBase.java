package Base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class TestBase {
	 WebDriver driver;
	Properties prop;
	//reading url from external file
//	public void readProp()throws IOException {
//		FileReader f1= new FileReader("D:\\MACHINE_TEST_ASISH\\Final-Assessment\\src\\test\\resources\\Config.properties");
//		Properties prop = new Properties();
//		prop.load(f1);
//	}
	//Basic configuratiuons
	@BeforeTest
	public void setUp() throws IOException {
	//	readProp();
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get( prop.getProperty("url"));
		driver.get("https://localfinds-two.vercel.app/");
		
	}
	@AfterClass
	public void tearDown() {
	if(driver!=null) {
			driver.quit();

	}

}
}