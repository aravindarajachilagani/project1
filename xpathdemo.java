//what is xpath
//XPath is unique locator of the element in application
//Xpath is a syntax or language for finding any element on the web page using XML path expression
//Xpath is used to  find out the location of element on a webpage using HTML DOM Structure

//types of xpath 

// absolute xpath(full xpath)

//identify the exact location of the element in HTML page from html tag to till the element.
// it begins with (/) which you can select the element from the root node
// examples;/html[1]/body[1]/div[6]/div[1]/div[2]/div[2]/form[1]/input[1]

//RElative xpath(partial xpath)

//Relative XPath find out the element based on the unique locators
//h starts from the middle of the HTML DOM Structure
//examples: //input[@id='small-searchterms']
//syntax    //tagname[@locator='value']


package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathdemo {

	public static void main(String[] args) {
	
     WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//xpath with single attribute
		
	//	driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("shirts");
		
		//xpath with multiple attribute

//driver.findElement(By.xpath("//input[@placeholder='Search store'][@aria-label='Search store']")).sendKeys("coat");	
		
		//xpath with 'AND'operator
		
	//if both attribute are correct then only it will locate element
	
//driver.findElement(By.xpath("//input[@placeholder='Search store'and @aria-label='Search store']")).sendKeys("coat");	
		
		//xpath with 'OR' operator
		
		// in this atleast one attribute should be match then it will locate the element
	
driver.findElement(By.xpath("//input[@placeholder='Search store'or @aria-label='Search666']")).sendKeys("coat");	
		
		
	
		
		
		
		
	}

}
