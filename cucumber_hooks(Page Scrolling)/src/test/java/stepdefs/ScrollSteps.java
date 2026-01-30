package stepdefs;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ScrollSteps {

    WebDriver driver;

    @When("I open chrome and navigate to cucumber.io")
    public void openChromeAndNavigate() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.get("https://cucumber.io/docs");
    }

    @Then("I scroll to the bottom of the page")
    public void scrollToBottom() throws InterruptedException {
    	
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	
    	for (int i = 0; i < 20; i++) {
    	    js.executeScript("window.scrollBy(0, 500);");
    	    Thread.sleep(300);
    	}
        driver.quit();
    }
}


       
//
//      
//        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");
//        while (true) {
//            js.executeScript("window.scrollBy(0, 800);"); 
//            Thread.sleep(300); 
//
//            long newHeight = (long) js.executeScript("return window.scrollY + window.innerHeight");
//            long pageHeight = (long) js.executeScript("return document.body.scrollHeight");
//
//          
//            if (newHeight >= pageHeight) break;
//
//
//            long checkHeight = (long) js.executeScript("return document.body.scrollHeight");
//            if (checkHeight != lastHeight) {
//                lastHeight = checkHeight;
//            }

