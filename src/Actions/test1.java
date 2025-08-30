package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test1 {
public static void main(String[] args) {
	
	String s1= "mom";
	
	String s2="";
	
	for(int i=(s1.length()-1);i>=0;i--) {
		s2=s2+s1.charAt(i);
	}
	
	System.out.println(s2);
	
	if(s1.equals(s2)) {
		System.out.println("string is palindrome");
	}
	else {
		System.out.println("string is not palindrome");
	}
}
}
