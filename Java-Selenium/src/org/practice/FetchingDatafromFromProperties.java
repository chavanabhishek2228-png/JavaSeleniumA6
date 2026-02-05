package org.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchingDatafromFromProperties
{
	public static void main(String[] args) throws IOException
	{
		File file = new File(".\\TestData\\DWS.properties");
		FileInputStream fis = new FileInputStream(file);
		Properties prop = new Properties();
		prop.load(fis);
		
		System.out.println("URL : "+prop.getProperty("url"));
		System.out.println("Email : "+prop.getProperty("email"));
		System.out.println("Password : "+prop.getProperty("pass"));
		System.out.println("Browser : "+prop.getProperty("browser"));
	}
}
