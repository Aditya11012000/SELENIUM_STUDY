package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
public static void main(String[] args) throws InterruptedException {
 
WebDriver dr = new ChromeDriver();
dr.manage().window().maximize();
dr.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_myfirst");
Thread.sleep(2000);
dr.switchTo().frame("iframeResult");
String s=dr.findElement(By.xpath("//h2[text()='My First JavaScript']")).getText();
System.out.println(s);

}
}
