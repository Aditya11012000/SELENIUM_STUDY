package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
public static void main(String[] args) throws InterruptedException {
WebDriver dr= new ChromeDriver();
dr.get("https://vctcpune.com/");
//dr.manage().window().maximize();
//String s=dr.findElement(By.xpath("//p[@class='bigtitle']")).getText();
//System.out.println(s);
dr.findElement(By.xpath("//a[text()='Courses']")).click();
Thread.sleep(2000);
//dr.findElement(By.xpath("//button[@class='react-responsive-modal-closeButton'")).click();
} 
}
