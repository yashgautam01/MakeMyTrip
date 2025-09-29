package utiles;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentReports {
	private static ExtentReports extent;
	private static ExtentTest test;
	
	public static void initReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("report/extentReport.html");
		extent=new ExtentReports();
		extent.attachReporter(spark);
		
	}
	
	public static void createTest(String Testname) {
		test = extent.createTest(Testname);
	}
	
	public static void log1 (String msg) {
		test.info(msg);
	}
	public static void flushreport() {
		extent.flush();
	}

	public static void log(String msg) {
		// TODO Auto-generated method stub
		
	}

}
