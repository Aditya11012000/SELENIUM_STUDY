package americanAirlines;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class FlightBookingMain {

	public static void main(String[] args) throws InterruptedException, IOException {
		FlightBookingMain fb= new FlightBookingMain();
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("start-maximized");
		opt.addArguments("disable-notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://www.americanairlines.in/intl/in/index.jsp");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		JavascriptExecutor js= ((JavascriptExecutor)driver);
		js.executeScript("window.scrollBy(500,500)");
		HomePage hm = new HomePage(driver);
		hm.selectRadioButton();
		hm.selectSourceCity("New");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		hm.selectDestinationCity("california");
		hm.selectAdults("1");
		hm.selectDate();
		hm.selectChildren("0");
//		fb.saveScreenshot(driver);
		Thread.sleep(2000);
		hm.searchFlight();		
		
		ChooseFlights ch = new ChooseFlights(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		js.executeScript("window.scrollBy(500,500)");
		Thread.sleep(1000);
		ch.sortBy();
		Thread.sleep(3000);
		ch.selectFlight();
		ch.continueBooking();
		
	}
	
	public void saveScreenshot(WebDriver dr) throws IOException {
		File src = ((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
		String ssName = RandomString.make(4);
		File destination = new File("C:\\ADITYA_SOFTWARE_TESTING\\JAVA\\Selenium\\src\\Screenshots\\"+ssName+".png");
		FileHandler.copy(src, destination);
	}

}
