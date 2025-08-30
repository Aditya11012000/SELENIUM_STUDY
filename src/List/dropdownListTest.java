package List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdownListTest {
	
	
public static void main(String[] args) {
	
	getWebPage("https://www.facebook.com/r.php?entry_point=login");
	
}

public static void getWebPage(String url)
{
	WebDriver dr = new ChromeDriver();
	dr.navigate().to(url); 
}
}
