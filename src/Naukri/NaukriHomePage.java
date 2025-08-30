package Naukri;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class NaukriHomePage {
	
@FindBy(xpath = "(//input[@Class='suggestor-input '])[1]") private WebElement designation;
@FindBy(xpath = "(//input[@Class='suggestor-input '])[2]") private WebElement jobLocation;
@FindBy(className = "dropArrowDD") private WebElement experience;

@FindBy(xpath = "//div[@class='drop-layer suggestor-drop-layer  direction-bottom ']/div[1]/uL/li[1]/div/span[1]/b") private WebElement selectedDesignation;
@FindBy(xpath = "//div[@id='sa-dd-scrollexpereinceDD']/div[1]/ul[1]/LI[4]/div/span") private WebElement selectedExp;
@FindBy(xpath = "//div[@class='drop-layer suggestor-drop-layer  direction-bottom ']/div[1]/ul/lI[1]/div/span[1]/b") private WebElement selectedLocation;

@FindBy(className = "qsbSubmit") private WebElement search;
public NaukriHomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	
}

public void enterDesignation(String desg) throws InterruptedException {
	designation.click();
	designation.sendKeys(desg);
	selectedDesignation.click();
	Reporter.log("Designation entered",true);
}

public void selectExperience() throws InterruptedException {
	experience.click();
	Thread.sleep(1000);
	selectedExp.click();
	Reporter.log("Experience selected",true);
}

public void enterLocation(String location) throws InterruptedException {
	jobLocation.click();
	jobLocation.sendKeys(location);
	Thread.sleep(1000);
	selectedLocation.click();
	Reporter.log("Location selected",true);
}
public void searchJob() throws InterruptedException {
	search.click();
}
}

