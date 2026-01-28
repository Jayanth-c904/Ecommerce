package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Authenticationpage {
	private WebDriver driver;
	final private By emailtf = By.id("email");
	final private By pswtf = By.id("passwd");
	final private By signinbtn = By.id("SubmitLogin");
	
	public Authenticationpage(WebDriver driver) {
		this.driver = driver;
	}
	public void entervalidemail(String emailvalue) {
		driver.findElement(emailtf).sendKeys("emailvalue");
	}
	public void entervalidpsw(String pswlvalue) {
		driver.findElement(pswtf).sendKeys("pswlvalue");
	}
	public void clicksubmit() {
		driver.findElement(signinbtn).click();
	}
	public void Loginpage(String emailvalue, String pswvalue) {
		driver.findElement(emailtf).sendKeys("emailvalue");
		driver.findElement(pswtf).sendKeys("pswlvalue");
		driver.findElement(signinbtn).click();
	}
}
