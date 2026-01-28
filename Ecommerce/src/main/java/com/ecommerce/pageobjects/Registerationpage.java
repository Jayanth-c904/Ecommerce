package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class Registerationpage {
private WebDriver driver;
final private By createmail = By.id("email_create");
final private By cratebutton = By.id("SubmitCreate");
final private By maleradio = By.id("id_gender1"); 
final private By firname = By.id("customer_firstname");
final private By lasname = By.id("customer_lastname");
final private By password = By.id("passwd");
final private By Days = By.id("days");
final private By Monthes = By.id("months");
final private By Years = By.id("years");
final private By check = By.id("newsletter");
final private By check1 = By.id("optin");
final private By submit = By.xpath("//span[.='Register']");

public Registerationpage(WebDriver driver) {
	this.driver = driver;
}
public void createmail(String newmail) {
	driver.findElement(createmail).sendKeys(newmail);
}
public void createbutton() {
	driver.findElement(cratebutton).click();
}
public void radiobtn() {
	driver.findElement(maleradio).click();
}
public void firstname(String first) {
	driver.findElement(firname).sendKeys(first);
}
public void lastname(String last) {
	driver.findElement(lasname).sendKeys(last);
}
public void password(String psw) {
	driver.findElement(password).sendKeys(psw);
}
public void date(String date) {
	Select dates = new Select(driver.findElement(Days));
	dates.selectByValue(date);
}
public void months(String month) {
	Select monthsss = new Select(driver.findElement(Monthes));
	monthsss.selectByValue(month);
	}
public void years(String year) {
	Select yrs = new Select(driver.findElement(Years));
	yrs.selectByValue(year);
	}
public void check() {
	driver.findElement(check).click();
}
public void check1() {
	driver.findElement(check1).click();
}
public void Submit() {
	driver.findElement(submit).click();
}
public void Registerpage(String newmail, String first, String last, String psw, String date, String month, String year) {
	driver.findElement(createmail).sendKeys("newmail");
	driver.findElement(cratebutton).click();
	driver.findElement(maleradio).click();
	driver.findElement(firname).sendKeys("first");
	driver.findElement(lasname).sendKeys("last");
	driver.findElement(password).sendKeys("psw");
//	driver.findElement(Days);
//	driver.findElement(Monthes);
//	driver.findElement(Years);
	new Select(driver.findElement(Days)).selectByValue("date");
    new Select(driver.findElement(Monthes)).selectByValue("month");
    new Select(driver.findElement(Years)).selectByValue("year");
	driver.findElement(check).click();
	driver.findElement(check1).click();
	driver.findElement(submit).click();
}
}