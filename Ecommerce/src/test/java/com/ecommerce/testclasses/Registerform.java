package com.ecommerce.testclasses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageobjects.Registerationpage;

public class Registerform {
	WebDriver driver;
	Registerationpage rp;
	@BeforeMethod
	public void precondition() {
		driver= new ChromeDriver();
		driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		
	}
	@Test
	public void inputs() {
		Registerationpage rp = new Registerationpage(driver);
		rp.Registerpage("jayanthgowdafireflink1345@gmail.com", "Jayanth", "C", "qwertyuiop", "24", "10", "2001");
	}
	@Test
	public void inputs1() {
		Registerationpage rp = new Registerationpage(driver);
		rp.Registerpage("jayanthgowdafireflink1345@gmail.com", "Jayanth", "C", "qw45", "24", "10", "2001");
	}
}
