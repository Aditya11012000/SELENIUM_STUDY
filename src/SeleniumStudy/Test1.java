package SeleniumStudy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test1 {
public static void main(String[] args) throws InterruptedException {
//	 ChromeOptions opt = new ChromeOptions();
//      opt.addArguments("incognito");
      WebDriver driver = new ChromeDriver();
//	driver.get("https://www.flipkart.com/");
//	 driver.close();
//driver.get("https://www.irctc.co.in/nget/train-search");
//
//	Thread.sleep(3000);
//	
//	driver.manage().window().maximize();
//	
//	Thread.sleep(3000);
//	driver.manage().window().minimize();
driver.get("https://www.youtube.com/");
//driver.get("https://www.google.com/search?q=lufthansa&oq=&gs_lcrp=EgZjaHJvbWUqCQgAECMYJxjqAjIJCAAQIxgnGOoCMgkIARAjGCcY6gIyCQgCECMYJxjqAjIJCAMQIxgnGOoCMgkIBBAjGCcY6gIyCQgFECMYJxjqAjIJCAYQIxgnGOoCMgkIBxAjGCcY6gLSAQw2MTYwODU0MmowajeoAgiwAgHxBfqWoRpOQZFA&sourceid=chrome&ie=UTF-8");
//driver.manage().window().maximize();
//WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(60));
//wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//h3[contains(text(),'Book your flight now')] ")));
//driver.findElement(By.xpath("//h3[contains(text(),'Book your flight now')] ")).click();
//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//driver.findElement(By.xpath("//button[@id='cm-acceptAll']")).click();
//Thread.sleep(2000);
//   driver.findElement(By.xpath("/html/body/div[2]/div[4]/div/div/div[2]/div/div/div[2]/div[1]/div/section/div[2]/div[1]/div/div/form/div[2]/div[1]/div/div[1]/div/div[1]/div[1]/div[1]/input")).sendKeys(" ");
     }
}
