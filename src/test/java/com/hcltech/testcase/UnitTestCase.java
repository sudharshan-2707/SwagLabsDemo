package com.hcltech.testcase;

import org.testng.annotations.Test;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.hcltech.common.BrowserFactory;

public class UnitTestCase {
	@BeforeSuite
	@Parameters({"browser"})
	public void setup(String browser) {
	    BrowserFactory.driverSetup(browser);
	}
	
	@Test
    public void verifyBrowserLaunch() {
        BrowserFactory.driver.get("https://www.saucedemo.com/");
        System.out.println("Title: " + BrowserFactory.driver.getTitle());
    }
	
	@AfterSuite
	public void tearDown() {
		BrowserFactory.driver.quit();
	}
}
