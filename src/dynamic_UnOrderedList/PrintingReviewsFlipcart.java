package dynamic_UnOrderedList;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintingReviewsFlipcart {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.flipkart.com/viewcart?exploreMode=true&preference=FLIPKART");
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		dr.findElement(By.name("q")).sendKeys("samsung s23");
		Thread.sleep(2000);
		dr.findElement(By.className("MJG8Up")).click();
		Thread.sleep(2000);
		
		int count = dr.findElements(By.xpath("(//div[@class='col col-7-12'])")).size();
//		System.out.println(count);
		
		for(int i=1; i<=count; i++) {
			String product = dr.findElement(By.xpath("(//div[@class='col col-7-12'])["+i+"]/div")).getText();
			if(product.contains("(Refurbished)")) {
				continue;
			}
			else {
				System.out.println("Product Name : "+product);
				String rating = dr.findElement(By.xpath("(//div[@class='col col-7-12'])["+i+"]/div[2]/span[1]/div")).getText();
				System.out.println("Rating : "+rating);
				String totalRatings = dr.findElement(By.xpath("(//div[@class='col col-7-12'])["+i+"]/div[2]/span[2]/span/span[1]")).getText();
				System.out.println("Total rating count : "+ totalRatings);
				String totalReviews= dr.findElement(By.xpath("(//div[@class='col col-7-12'])["+i+"]/div[2]/span[2]/span/span[3]")).getText();
				System.out.println("Total reviews : "+ totalReviews);
				System.out.println();
				System.out.println();
			}
		}
	
	}
}
