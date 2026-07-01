package smokeSuite.AmazonE2E;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SerachResult 
{
	 WebDriver driver;
	 WebDriverWait wait1;
	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofMinutes(10));
	 @FindBy(xpath="//a[@class='a-link-normal s-no-outline']")
	   private List <WebElement> product ;
	 
	 public SerachResult(WebDriver driver)
	    {
		 this.wait1= new WebDriverWait(driver,Duration.ofMinutes(10));
	    	PageFactory.initElements(driver,this);
	    }
	     
	    public void ClickOnFirstProduct() throws InterruptedException
	    {
	    	wait.until(ExpectedConditions.elementToBeClickable(product.get(0))).click();
	    	
	    	//product.get(0).click();
	    }
	    
	  
	    
		

}
