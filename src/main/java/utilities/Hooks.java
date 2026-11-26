package utilities;

import java.io.File;
import java.sql.DriverManager;
import java.time.LocalDateTime;
import java.util.Date;

import org.apache.commons.compress.utils.FileNameUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks
{
	
	@Before(order = 1)
	public static void init(Scenario scenario) {
		
//		BasicDefinitions.TC_id = scenario.getName().split("-")[0].trim();
//		BasicDefinitions.tc_id = BasicDefinitions.TC_id.get();
//		BasicDefinitions.TC_Description = scenario.getName().split("-")[1].trim();
//		BasicDefinitions.tc_Description = BasicDefinitions.TC_Description.get();
//		BasicDefinitions.FeatureName = FileNameUtils.getBaseName(scenario.getUri().toString());
//		BasicDefinitions.featureName = BasicDefinitions.FeatureName.get();
		
		BasicDefinitions.getScenario().set(scenario);
		scenario = BasicDefinitions.getScenario().get();
		
		BasicDefinitions.getTC_id().set(scenario.getName().split("-")[0].trim());
		BasicDefinitions.getTC_Description().set(scenario.getName().split("-")[1].trim());
		BasicDefinitions.getFeatureName().set(FileNameUtils.getBaseName(scenario.getUri().toString()));
		BasicDefinitions.getTC_id();
		BasicDefinitions.getTC_Description();
		BasicDefinitions.getFeatureName();
		
		BasicDefinitions.startTime.set(LocalDateTime.now());
		
		BasicDefinitions.getScenario().get().log(
			    "Browser: " + System.getProperty("browser", "chrome")
			);

			BasicDefinitions.getScenario().get().log(
			    "Thread ID: " + Thread.currentThread().getId()
			);

			BasicDefinitions.getScenario().get().log(
			    "Start Time: " + BasicDefinitions.startTime.get()
			);
		
		System.out.println(
		        "STARTED: " + scenario.getName()
		        + " | Thread: " + Thread.currentThread().getId()
		        + " | Time: " + LocalDateTime.now()
		    );
	}
	
	@AfterStep
	public static void appendScreenshot() {
		
		try {
			
			WebDriver driver = BasicDefinitions.getDriver();
	        Scenario scenario = BasicDefinitions.getScenario().get();
		byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		
		scenario.attach(screenshot, "image/png", "Screenshot of this step:");
		}
		catch(Exception e) {
			Assert.fail("Unable to take screenshot"+e);
		}
		
	}
	
	@After
	public void afterScenario(Scenario scenario) {

	    System.out.println(
	        "FINISHED: " + scenario.getName()
	        + " | Thread: " + Thread.currentThread().getId()
	        + " | Time: " + LocalDateTime.now()
	    );
	    
	    LocalDateTime endTime = LocalDateTime.now();

	    BasicDefinitions.getScenario().get().log(
	        "End Time: " + endTime
	    );

	    BasicDefinitions.getScenario().get().log(
	        "Execution Duration: " +
	        java.time.Duration.between(
	            BasicDefinitions.startTime.get(), endTime
	        ).toMillis() + " ms"
	    );
	}
}