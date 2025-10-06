package selenium;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class broswer {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	//get url
	driver.get("https://testautomationpractice.blogspot.com/");
	//getTitile
	System.out.println(driver.getTitle());
	// get the current url
	System.out.println(driver.getCurrentUrl());
	//get the page source
	System.out.println(driver.getPageSource());
	//get window handle
	String windowid = driver.getWindowHandle();
    System.out.println("window ID:"+windowid);   //window ID:1F68038FCB7C900071C4AFED5C2C9F8A
    
    //get window handles()
    driver.findElement(By.linkText("merrymoonmary")).click();
    
	Set<String> windowsids=driver.getWindowHandles();
	//System.out.println(windowsids);
	}

}
