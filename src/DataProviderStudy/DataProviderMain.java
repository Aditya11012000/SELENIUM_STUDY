package DataProviderStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderMain {
  @Test(dataProvider = "user2")
  public void f(String fname, String lname,String mobile, String pass) {
	  
	  WebDriver dr= new ChromeDriver();
	  dr.get("https://www.facebook.com/campaign/landing.php?campaign_id=14884913640&extra_1=s%7Cc%7C589460569870%7Cb%7Cfacebook%20create%20account%7C&placement=&creative=589460569870&keyword=facebook%20create%20account&partner_id=googlesem&extra_2=campaignid%3D14884913640%26adgroupid%3D128696221432%26matchtype%3Db%26network%3Dg%26source%3Dnotmobile%26search_or_content%3Ds%26device%3Dc%26devicemodel%3D%26adposition%3D%26target%3D%26targetid%3Dkwd-12091220328%26loc_physical_ms%3D9062237%26loc_interest_ms%3D%26feeditemid%3D%26param1%3D%26param2%3D&gad_source=1&gclid=Cj0KCQjw2N2_BhCAARIsAK4pEkU_SZ78P0XJHeM8bXoLu_0hv1m0qdmVMknwkrePFm9QjqOrIXhorOYaAh0qEALw_wcB");
	  dr.manage().window().maximize();
	  
	    WebElement fName = dr.findElement(By.name("firstname"));
	    WebElement lName =  dr.findElement(By.name("lastname"));
	    WebElement mobNo =  dr.findElement(By.name("reg_email__"));
	    WebElement password = dr.findElement(By.name("reg_passwd__"));
	    
	    fName.sendKeys(fname);
	    lName.sendKeys(lname);
	    mobNo.sendKeys(mobile);
	    password.sendKeys(pass);
	    
  }
  
  @DataProvider(name = "user1")
  public String[][] userData1(){
	  String[][] data = {{"Rohit", "Sharma", "91819181918", "pass@123"},{"Virat", "Kohli", "8888888888", "pass@567"}};
	  return data;
  }
  
  @DataProvider(name="user2")
  public String[][] userData2(){
	  String[][] data = {{"Jasprit", "Bumrah", "7777777777", "pass@009"},{"Akshar", "Patel", "5555555555", "pass@111"}};
      return data;
  }
}
