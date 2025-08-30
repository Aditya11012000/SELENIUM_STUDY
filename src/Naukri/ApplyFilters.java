package Naukri;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class ApplyFilters {
@FindBy(xpath = "//span[@title='Work from office']") private WebElement wfo;
@FindBy(xpath = "//span[@title='Hybrid']") private WebElement hybrid;
@FindBy(xpath = "//span[@title='Remote']") private WebElement remote;
@FindBy(xpath = "(//div[@class='styles_filterOptns__1vq77'])[3]/a/span") private WebElement viewDepartments;
@FindBy(xpath = "//div[@class='styles_expanded-filters-container__iPSSS']/div[2]/div/div/div/label/p/span[1]") private List<WebElement> selectDepartments;
@FindBy(xpath = "//div[@class='styles_filter-apply-btn__MDAUd ']") private WebElement applyDepartments;
@FindBy(xpath = "//div[@class='swiper-scrollbar']/div") private WebElement  slider;

@FindBy(xpath = "//button[@id='filter-freshness']/i") private WebElement freshness;
@FindBy(xpath = "//ul[@class='styles_ss__menu__9TuCu styles_dropdown-layer__84Iik']/li/a/span") private List<WebElement> selectFreshness;

public ApplyFilters(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void selectWorkMode(String mode) {
	String office=wfo.getText();
	String hybridMode = hybrid.getText();
//	String remoteMode=remote.getText();
	if(office.contains(mode)) {
		wfo.click();
		Reporter.log("wfo selected",true);
	}
	else if(hybridMode.contains(mode)) {
		hybrid.click();
		Reporter.log("Hybrid selected",true);
	}
	else {
		remote.click();
		Reporter.log("Remote selected",true);
	}
}

public void selectDepartment(String dept1, String dept2, String dept3, WebDriver dr) throws InterruptedException {
	viewDepartments.click();
	Thread.sleep(1000);
	
	for(WebElement el:selectDepartments) {
		String text= el.getText();
		if(text.contains(dept1)||text.contains(dept2)||text.contains(dept3)) {
			el.click();
			Thread.sleep(2000);
			Utility.scrollPage(dr, slider);
			Thread.sleep(2000);
		}
	}
	applyDepartments.click();
	Reporter.log("Department selected.",true);
}

public void selectFreshnessByDays(String days) throws InterruptedException {
	freshness.click();
	Thread.sleep(2000);
	for(WebElement el: selectFreshness) {
		if(el.getText().contains(days)) {
			el.click();
		}
	}
}

}
