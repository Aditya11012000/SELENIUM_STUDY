package Scrolling;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr= new ChromeDriver();
	dr.get("https://vctcpune.com/");
//	dr.manage().window().maximize();
	Thread.sleep(2000);
	
	JavascriptExecutor js = ((JavascriptExecutor)dr);
	js.executeScript("window.scrollBy(200,1000)");
	Thread.sleep(2000);
//	js.executeScript("window.scrollBy(80,500)");
	Thread.sleep(2000);
//	js.executeScript("window.scrollBy(80,-2000)");


}
}
