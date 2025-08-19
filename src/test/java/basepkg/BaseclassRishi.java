package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Rishilogin;

public class BaseclassRishi {
public static WebDriver driver;
public Rishilogin login;

@BeforeTest
public void setUp()
{
	driver=new ChromeDriver();
	driver.get("https://www.rishikaherbals.com/");
}
@BeforeMethod
public void method()
{
	login=new Rishilogin(driver);
}
}
