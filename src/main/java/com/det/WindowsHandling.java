package com.det;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class WindowsHandling {
	
	    public static void main(String[] args)throws InterruptedException, IOException{
		System.setProperty("webdriver.edge.driver", "C:\\Users\\USER\\eclipse-workspace\\WindowsHandling\\target\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		
		WebElement search=driver.findElement(By.xpath("//input[@type=\"text\"]"));
		search.sendKeys("Redi Mobiles");
		search.sendKeys(Keys.ENTER);
		
		driver.findElement(By.xpath("//div[contains(@class,'KzDlHZ')][1]")).click();
		driver.findElement(By.xpath("//div[contains(@class,'KzDlHZ')][1]")).click();
		driver.findElement(By.xpath("//div[contains(@class,'KzDlHZ')][1]")).click();

		String Pwin =driver.getWindowHandle();
		Set<String> Allwin =driver.getWindowHandles();
		
		List <String> l=new ArrayList(Allwin);
		for (int i =0;i<l.size();i++) {
			driver.switchTo().window(l.get(3));
		}
		      WebElement ac =driver.findElement(By.xpath("//button[text()=\"Add to cart\"]"));
		      ac.click();
		      
		      TakesScreenshot ts =(TakesScreenshot) driver;
		      File src =ts.getScreenshotAs(OutputType.FILE);
		      File des =new File("C:\\Users\\USER\\eclipse-workspace\\WindowsHandling\\target\\Penitta.png");
		      FileUtils.copyFile(src,des);
	    }


}

