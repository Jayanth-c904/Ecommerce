package com.ecommerce.testclasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageobjects.Authenticationpage;

public class Loginform {
	WebDriver driver;
	Authenticationpage ap;
	@BeforeMethod
	public void precondition() {
		driver= new ChromeDriver();
		driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
		
	}
	@Test
	public void empty_fields() {
		Authenticationpage ap = new Authenticationpage(driver);
		ap.Loginpage(" "," ");
	}
	
	@Test
	public void invalid_data() {
		Authenticationpage ap = new Authenticationpage(driver);
		ap.Loginpage("qspgmail@.com","passwordval");
	}
	}
