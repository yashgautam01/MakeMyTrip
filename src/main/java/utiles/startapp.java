package utiles;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class startapp {
	
	public static Page pg = null;
	 static Browser br = null;
	 
	 
	public static Page selectBrowser() {
		
	
		try {
		String browser = filereader.get("browser");
		Playwright pl  = Playwright.create();
		if("firefox".equalsIgnoreCase(browser)) {
			br = pl.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			
		}else if ("chorme".equalsIgnoreCase(browser)) {
			br= pl.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		return br.newPage();
		
		
		
	}
	
	
	

}
