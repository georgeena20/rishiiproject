package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Rishilogin {
	WebDriver driver;
	@FindBy(xpath="//div[contains(@class,'product-item')]") WebElement allproducts;

	
	public Rishilogin(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void allproductsClick()
	{
		allproducts.click();
	}
}
