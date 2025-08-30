package chromeOptions;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Practice1 {
public static void main(String[] args) throws InterruptedException {
	  ChromeOptions opt = new ChromeOptions();
//     opt.addArguments("incognito");
//	 opt.addArguments("start-maximized");
//	 opt.addArguments("headless");
//	 opt.addArguments("disable-extensions");
//	 opt.addArguments("disable-popup-blocking");
//	 System.out.println(opt.addArguments("version"));
//	 opt.addArguments("disable-infobars");
	
	ArrayList<String> list = new ArrayList<String>();
//	list.add("incognito");
	list.add("start-maximized");
	opt.addArguments(list);
	WebDriver dr= new ChromeDriver(opt);
	dr.get("https://www.makemytrip.com/");
	Thread.sleep(2000);
}
}
