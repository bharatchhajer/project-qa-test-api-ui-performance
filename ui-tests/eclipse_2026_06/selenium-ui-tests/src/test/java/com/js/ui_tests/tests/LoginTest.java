package com.js.ui_tests.tests;

import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {
	WebDriver driver = null;
	WebDriverWait webDriverWait = null;
	
	@BeforeMethod(alwaysRun = true)
	public void setup() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless", "--no-sandbox",
                    "--disable-dev-shm-usage", "--disable-gpu");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(0) );
		String baseUrl = System.getenv("BASE_URL");
		if (baseUrl == null || baseUrl.trim().equals("")) {
		    baseUrl = "https://thinking-tester-contact-list.herokuapp.com"; 
		}
		driver.get( baseUrl );
		
		webDriverWait = new WebDriverWait( driver, Duration.ofSeconds(120) );
	}
	
	@Test(groups = "e2e")
	public void test_valid_login() {
		String urlString = URI.create( driver.getCurrentUrl() )
				.resolve("/")
				.toString();
		driver.get( urlString );
		webDriverWait.until(ExpectedConditions.urlContains("contact-list"));
		driver.findElement( By.id("email") ).sendKeys( "bharatchhajer.work@gmail.com" );
		driver.findElement( By.id("password") ).sendKeys( "bharatchhajer" );
		driver.findElement( By.id("submit") ).click();
		webDriverWait.until(ExpectedConditions.urlContains("contactList"));
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}

}
