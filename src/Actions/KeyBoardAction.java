package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardAction {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		dr.manage().window().maximize();
		Thread.sleep(2000);
          WebElement month= dr.findElement(By.id("month"));
          Actions act = new Actions(dr);
          
          act.click(month).perform();
      	Thread.sleep(2000);
//      	  act.sendKeys(Keys.ARROW_UP).perform();
//       	Thread.sleep(1000);
//       	act.sendKeys(Keys.ba).perform();
//     	Thread.sleep(1000);
//     	act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).build().perform();
//        	act.sendKeys(Keys.ARROW_DOWN, Keys.ARROW_DOWN,Keys.ARROW_DOWN).perform();
//        	act.sendKeys(Keys.ENTER).perform();
          	Thread.sleep(2000);
        	act.sendKeys(Keys.SHIFT).perform();
        	act.sendKeys(Keys.ZENKAKU_HANKAKU).perform();

	}

}
