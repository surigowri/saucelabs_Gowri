package io.github.gowri.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class PageClass {

    WebDriver driver;

    public PageClass(WebDriver driver) {
        this.driver = driver;
    }
	
	String txt_Username = "//input[@id='user-name']";
	String txt_Password = "//input[@id='password']";
	String btn_Login = "//input[@id='login-button']";
	
	String txt_Title = "//div[text()='Swag Labs']";
	
	String btn_Addtocart = "//button[@id='add-to-cart-sauce-labs-backpack']";
	String img_Addtocart ="//div[@id='shopping_cart_container']";
	String btn_Checkout = "//button[@id='checkout']";
	String txt_FName = "//input[@id='first-name']";
	String txt_LName = "//input[@id='last-name']";
	String txt_Postalcode = "//input[@id='postal-code']";
	String btn_Continue = "//input[@id='continue']";
	
	String btn_Finish = "//button[@id='finish']";
	String txt_CheckoutComplete = "//span[text()='Checkout: Complete!']";
	String txt_ConfirmationTxt = "//h2[text()='Thank you for your order!']";
	
	String txt_ErrorMsg = "//h3[text()='Epic sadface: Username and password do not match any user in this service']";
	String txt_Text = "//div[@id='root']";
	
	public void loginPage()
	{
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
	}
	public void enter_UserName()
	{
		driver.findElement(By.xpath(txt_Username)).sendKeys("standard_user");
		
	}
	
	public void enter_Password()
	{
		
		driver.findElement(By.xpath(txt_Password)).sendKeys("secret_sauce");
	   
	}
	
	public void click_LoginButton()
	{
		 driver.findElement(By.xpath(btn_Login)).click();
	}
	
	public void homePage() 
	{
		
		String txt_Title = driver.getTitle();
		Assert.assertEquals(txt_Title, "Swag Labs");

	}
	
	public void click_AddToCart_Btn()
	{
		driver.findElement(By.xpath(btn_Addtocart)).click();
	}
	
	public void click_AddToCart_Icon()
	{
		driver.findElement(By.xpath(img_Addtocart)).click();
	}
	
	public void click_CheckOut_Btn()
	{
		driver.findElement(By.xpath(btn_Checkout)).click();
	}
	
	public void enter_CustomerDetails()
	{
		driver.findElement(By.xpath(txt_FName)).sendKeys("gowri");
		driver.findElement(By.xpath(txt_LName)).sendKeys("rao");
		driver.findElement(By.xpath(txt_Postalcode)).sendKeys("623707");
	}
	public void click_Continue_Btn()
	{
		driver.findElement(By.xpath(btn_Continue)).click();
	}
	public void click_Finish_Btn()
	{
		driver.findElement(By.xpath(btn_Finish)).click();
	}
	
	public void vrfy_CheckOut()
	{
    boolean text =  driver.findElement(By.xpath(txt_CheckoutComplete)).isDisplayed();
   

	}
	
	public void vrfy_ConfirmationPage()
	{
    boolean text =  driver.findElement(By.xpath(txt_ConfirmationTxt)).isDisplayed();

	}

	public void invalid_Credentials()
	{
        driver.findElement(By.xpath(txt_Username)).sendKeys("standard_user");		
		driver.findElement(By.xpath(txt_Password)).sendKeys("secretsauce");
		 driver.findElement(By.xpath(btn_Login)).click();
	}
	
	public void vrfy_ErrorMessage()
	{
    boolean text =  driver.findElement(By.xpath(txt_ErrorMsg)).isDisplayed();

	}
	
	
	
}
