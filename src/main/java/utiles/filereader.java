package utiles;

import java.io.FileInputStream;
import java.util.Properties;

public class filereader {
	
	public static String get(String str ) {
		try {
			Properties pro = new Properties();
			pro.load(new FileInputStream("C:\\Users\\ygautam1\\eclipse-workspace\\newproject\\MAKEMYTRIP\\src\\test\\resources\\config\\configure.properties"));
			return pro.getProperty(str);
		}
		catch(Exception e) {
			System.out.println(e);
			return null;
		}
		
	}

}
