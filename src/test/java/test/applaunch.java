package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import utiles.extentReports;
import utiles.startapp;


public class applaunch {
	Page pg;
	@BeforeClass
	public void start() {
		extentReports.initReport();
		extentReports.createTest("testing webpage for flight");
		pg = startapp.selectBrowser();
		extentReports.log1("browser launched");
		extentReports.log1("launched");
	}
	@Test
	public void test() throws InterruptedException {
		pg.navigate("https://www.makemytrip.com/");
		Thread.sleep(3000);
		extentReports.log1("reached to application");
		pg.locator("//span[@class=\"commonModal__close\"]").click();
		Thread.sleep(3000);
		extentReports.log1("clicked on application");
		
		pg.locator("//label[@for=\"fromCity\"]").click();
		Thread.sleep(3000);
		extentReports.log1("city selected");
		pg.locator("//input[@placeholder=\"From\"]").fill("Goa");
		Thread.sleep(3000);
		extentReports.log1("goa entered");
		pg.locator("//p[text()='Goa - Dabolim Airport, India']").click();
		Thread.sleep(3000);
		
		
		
		
		pg.locator("//label[@for=\"departure\"]").click();
		Thread.sleep(3000);
		pg.locator("//div[@aria-label=\"Tue Oct 07 2025\"]").click();
		Thread.sleep(3000);
		
		pg.locator("//a[@class=\"primaryBtn font24 latoBold widgetSearchBtn \"]").click();
		Thread.sleep(3000);
	}
	@AfterClass
	public void close() {
		pg.close();
		extentReports.log1("browser closed");
		extentReports.flushreport();
		
		
		
	}

}
