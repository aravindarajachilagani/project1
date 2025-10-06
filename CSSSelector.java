//CSS selector
// it is used to identify and locate web elements based on their 

// tag id ,tag class, tag attribute, tag class attribute
// it is represented by tag#id, tag.classname, tag[attribute="value"],
// tag.classname[attribute="value"]

// different bw tag class and tag classname[attribute="value"]
//httml crtl+f to check it works in inspect


package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

	public static void main(String[] args) {

             WebDriver driver=new ChromeDriver();
            driver.get("https://demo.nopcommerce.com/");	
            driver.manage().window().maximize();  // maximize the window
   
            //tag id      syntax tag#id    # is important 
       driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("pants");
		//tag name input      value of id is small-searchterms
		
		//tag class  tag.classname
//type 1 driver.findElement(By.cssSelector("input#search-box-text")).sendKeys("pants");
		
		driver.findElement(By.cssSelector(".search-box-text")).sendKeys("pants");
		
       // tag attribute syntax     tag[attribute='value']
//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("pants");
       
      //in this without input we can write  
driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("pants");
       
       //tag class attribute             tag.classname[attribute="value"]

driver.findElement(By.cssSelector("input[search-box-text[name=\"q\"]")).sendKeys("pants");

       //type 2 without input
driver.findElement(By.cssSelector("[search-box-text[name=\"q\"]")).sendKeys("pants");

       
       
       
       
       
       
       
       
       
       
       
       
       
	}

}
