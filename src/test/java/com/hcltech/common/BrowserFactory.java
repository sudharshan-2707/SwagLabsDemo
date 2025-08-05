package com.hcltech.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserFactory {
	public static WebDriver driver;

	public static void driverSetup(String browser) {
		System.out.println("Initializing browser: " + browser);
		if (browser.equalsIgnoreCase("chrome")) {
        System.setProperty("webdriver.chrome.driver", "C:\\Java\\SwagLabs\\Driver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
		} else {
        System.setProperty("webdriver.edge.driver", "C:\\Java\\SwagLabs\\Driver\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
		}
	}

}
