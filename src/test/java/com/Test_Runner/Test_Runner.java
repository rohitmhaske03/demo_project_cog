package com.Test_Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
	    features = "src/test/resourse/Feature",// path of feaure folder
	   // glue = {"com.stepDefinitionTestNG", "com.hooks"},
	    		 glue = {"step_definitions"},//pkg where we are writing implemntation logic 
	    				 plugin = {
	    						    "pretty",
	    						    "html:target/Cucumber.html",
	    						    "json:target/cucumber.json",
	    						    "junit:target/cucumber.xml"
	    						   // "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	    						},
	    monochrome = true,
	    tags = "@LoginPass"
	)
 
 
	public class Test_Runner extends AbstractTestNGCucumberTests {
		
		
	}
 