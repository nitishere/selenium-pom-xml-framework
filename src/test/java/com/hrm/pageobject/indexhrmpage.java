package com.hrm.pageobject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class indexhrmpage {
	WebDriver ldriver;
	
	public indexhrmpage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	 @FindBy(name="username") WebElement uname;
	 @FindBy(name="password") WebElement passwd;
	 @FindBy(xpath="//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button") WebElement SignIN;
	 
	 
	 public void entername(String name) {
		 uname.sendKeys(name);
	 }
	 public void enterpass(String pass) {
		 passwd.sendKeys(pass);
	 }
	
	 public void clickbut() {
		// TODO Auto-generated method stub
		 SignIN.click();
	 }
	 

}
