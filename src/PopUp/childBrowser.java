package PopUp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class childBrowser {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver dr = new ChromeDriver();
	dr.get("https://skpatro.github.io/demo/links/");
	dr.manage().window().maximize();
	Thread.sleep(2000);
	
	//Currently the focus is on the main window.
	dr.findElement(By.name("NewWindow")).click();  // To open the new window i.e. child window
	Thread.sleep(2000);
	String address = dr.getWindowHandle();   //To get ID of main page 
	System.out.println(address);
	
	//To get address of main page as well child browser
	Set<String> allWindow = dr.getWindowHandles();
	ArrayList<String> al = new ArrayList<String>(allWindow);// Arraylist to maintain the order of insertion
	
	// To switch the focus to child window by id stored at 1st index in arraylist
	 dr.switchTo().window(al.get(1));
	 dr.manage().window().maximize();
//	 System.out.println("****"+dr.getTitle());
	 
	 //Accessing the child window elements
	 String text = dr.findElement(By.xpath("//p[contains(text(),'Area of expertise in')]")).getText();
	 System.out.println(text);
		Thread.sleep(2000);
		
		/*Here we can not access the element of main page now 
		     because focus is on the child window. We need to switch the focus first.*/
      //	dr.findElement(By.name("home")).click(); 

     dr.switchTo().window(al.get(0));  // This will switch focus to zero index i.e. main frame
	 dr.findElement(By.name("home")).click();
	
	Iterator<String> it = al.iterator();
	System.out.println(it.next());
	System.out.println(it.next());
}
}
