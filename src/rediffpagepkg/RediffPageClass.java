package rediffpagepkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RediffPageClass {
	
	
	WebDriver driver;
	
	@FindBy(xpath="//input[contains(@name,\"name\")]")
	WebElement fullName;
	
	@FindBy(xpath="//input[contains(@id,\"login\")]")
	WebElement rediffId;
	
	@FindBy(xpath="//input[contains(@name,\"btnchkavail\")]")
	WebElement checkAvailBtn;
	
	@FindBy(xpath = "//input[contains(@name,\"passwd\")]")
	WebElement passWord;
	
	@FindBy(xpath = "//input[contains(@name,\"confirm_passwd\")]")
	WebElement retypePswd;
	
	@FindBy(xpath = "//*[contains(@name,\"DOB_Day\")]")
	WebElement selectDay;
	
	@FindBy(xpath = "//*[contains(@name,\"DOB_Month\")]")
	WebElement selectMonth;
	
	@FindBy(xpath = "//*[contains(@name,\"DOB_Year\")]")
	WebElement selectYear;
	
	@FindBy(xpath = "//form[@name='register_mail']/div/div[9]/div/label[2]/input")
	WebElement radioFemale;
	
	@FindBy(xpath = "//*[@id=\"country\"]")
	WebElement selectCountry;
	
	@FindBy(xpath = "//*[contains(@name,\"city\")]")
	WebElement selectCity;
	
	@FindBy(xpath = "//*[contains(@name,\"altemail\")]")
	WebElement altEmail;
	
	@FindBy(xpath = "//*[@id=\"country_id\"]/ul") //the dropdown is shown as list
	WebElement selectCountryCode;
	
	@FindBy(xpath = "//*[contains(@name,\"mobno\")]")
	WebElement mobileNo;
	
	@FindBy(xpath = "/html/body/div[2]/div[2]/form/div/div[19]/input")
	WebElement captchaCode;
	
	@FindBy(xpath = "//*[@id=\"Register\"]")
	WebElement createAccBtn;
	
	//constructor
	public RediffPageClass(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void checkAvailID(String fName, String redifID) throws InterruptedException
	{
		fullName.sendKeys(fName);
		rediffId.sendKeys(redifID);
		checkAvailBtn.click();
		Thread.sleep(4000);
	}
	
	public void scrollPage()
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,250)", "");
	}
	
	public void pswdCheck(String pwd, String rePwd)
	{
		passWord.sendKeys(pwd);
		retypePswd.sendKeys(rePwd);
	}
	
	public void selectDOB(int day, String month, String year)
	{
		Select d = new Select(selectDay);
		d.selectByIndex(day);
		
		Select m = new Select(selectMonth);
		m.selectByVisibleText(month);
		
		Select y = new Select(selectYear);
		y.selectByValue(year);
	}
	
	public void selectGender()
	{
		radioFemale.click();
	}
	
	public void selectCountryCity(String country, String city)
	{
		Select cntry = new Select(selectCountry);
		cntry.selectByVisibleText(country);
		
		Select cty = new Select(selectCity);
		cty.selectByVisibleText(city);
	}
	
	public void recoveryMail(String recEmail)
	{
		altEmail.sendKeys(recEmail);
	}
	
	public void mobileNum(String num)
	{
		mobileNo.sendKeys(num);
	}
	
	public void captcha(String captchacode) throws InterruptedException
	{
		captchaCode.sendKeys(captchacode);
		Thread.sleep(3000);
	}

	public void createAcc()
	{
		createAccBtn.click();
	}
}
