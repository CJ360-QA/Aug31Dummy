package testCase;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClass.BaseClass;
import pageObject.HomePage;
import utils.RetryAnalyzer;

public class HomeTest  extends BaseClass{
	
	
	@Test (priority=1, groups= {"smoke","reg"},retryAnalyzer= RetryAnalyzer.class, description="test 1", dataProvider="dp")
	public void t1(String name, String pass) {
		HomePage hp=new HomePage();
		hp.login(prop.getProperty("username"), pass);
		Assert.assertEquals(hp.display(), true);
		SoftAssert sa=new SoftAssert();
		sa.assertTrue(hp.selected());
		sa.assertFalse(hp.verifytitle());
	}
	
	@Test (priority=2, invocationCount=2, dependsOnMethods= {"t1"}, dependsOnGroups= {"smoke"}, enabled=false)
	public void t2() {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		 int length=links.size();
		 int dup=0;
		 for(int i=0; i<links.size(); i++) {
			 String txt1=links.get(i).getText();
	
			 for(int j=i+1; j<links.size(); j++) {
				 String txt2=links.get(i).getText();
				 
				 if(txt1.equals(txt2)) {
					dup++;
					System.out.println("duplicate is:"+txt1);
				 }
			 }
		 }
		 
		 System.out.println(dup);
}
	
	@Test
	public void t3() {
		List<WebElement> links=driver.findElements(By.tagName("img"));
		
		for(int i=0; i<links.size(); i=i+2) {
			links.get(i).click();
		}
	}
	
	@Test
	public void t4() {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		for(int i=0; i<links.size(); i++) {
			String txt=links.get(i).getText();
			
			if(txt.contains("baloon") && txt.length()==5) {
				links.get(i).click();
			}
		}
	}
	
	@Test
	public void t5() throws IOException {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		for(int i=0; i<links.size(); i++) {
			
			String href=links.get(i).getAttribute("href");
			
			if(href.isEmpty() || href==null) {
				System.out.println("this link value is empty:"+href);
				continue;
			}
			
			URL linkUrl=new URL(href); 
			HttpURLConnection conn=(HttpURLConnection) linkUrl.openConnection();
			conn.setConnectTimeout(4000);
			conn.setReadTimeout(4000);
			conn.connect();
			
			if(conn.getResponseCode()<400) {
				System.out.println("valid link:"+href +" with response code"+ conn.getResponseCode());
			}else {
				System.out.println("broken link:"+href+"with response msg"+conn.getResponseMessage());
			}
		}
	}
	
	@Test
	public void t6() {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		for(int i=0; i<links.size(); i++) {
			String txt=links.get(i).getText();
			if(links.get(i).isDisplayed()) {
				System.out.println(txt);
			}
			if(links.get(i).isEnabled()) {
				System.out.println(txt);
			}
			
			
			
		}
	}
	
	@Test
	public void t7() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		Wait<WebDriver> mywait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
	
	
	WebElement el1= wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(null)));
			WebElement el2=mywait.until(ExpectedConditions.elementToBeClickable(By.name(null)));
			WebElement el3=wait.until(new Function<WebDriver, WebElement>(){
				public WebElement apply(WebDriver driver) {
					return driver.findElement(By.name(null));
				}
			});
			WebElement el4= driver.findElement(By.name(null));
			
			Actions act=new Actions(driver);
			act.moveToElement(el1).moveToElement(el4).click().perform();
			act.dragAndDrop(el1, el4).perform();
			act.clickAndHold(el1).moveToElement(el4).release().perform();
			act.moveToElement(el1).keyDown(Keys.SHIFT).click(el2).moveToElement(el4).release().keyUp(Keys.SHIFT).perform();
			el1.sendKeys("path");
			act.sendKeys(Keys.END).perform();
			
			JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", el1);
			js.executeScript("arguments[0].click();", el2);
			js.executeScript("window.scrollTo(0, 500);");
			js.executeScript("arguments[0].style.display='block';", el4);
	
	
	}
	
	@Test
	public void t8() {
		
	}
		
	

}
