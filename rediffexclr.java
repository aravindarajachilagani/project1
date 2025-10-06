package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class rediffexclr {

	
	public static void main(String[]args) {
	
	WebDriver driver=new ChromeDriver();
	driver.get("http://rediff.com");
	driver.manage().window().maximize();
	
	
	List<WebElement>links_Count=(List<WebElement>) driver.findElement(By.tagName("a"));
	
	List<WebElement>images_count=driver.findElements(By.tagName("img"));
	if(links_Count.size()>images_count.size())
		System.out.println("Number of links are greater than images");
	else
		System.out.println("Number of Links are not greater than images");
	
	
	}
}
