package org.testNGAnnotation;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigAnnotation 
{
	@Test
	public void testCase1()
	{
		Reporter.log("@Test Method1",true);
	}
	@Test
	public void testCase2()
	{
		Reporter.log("@Test Method2",true);
	}
	@Test
	public void testCase3()
	{
		Reporter.log("@Test Method3",true);
	}
	@BeforeMethod
	public void beforeMethod()
	{
		Reporter.log("@BeforeTest Method",true);
	}
	@AfterMethod
	public void afterMethod()
	{
		Reporter.log("@AfterTest Method",true);
	}
	@AfterTest
	public void afterTest()
	{
		Reporter.log("@AfterTest",true);
	}
	@AfterSuite
	public void afterSuite()
	{
		Reporter.log("@AfterSuite",true);
	}
	@AfterClass
	public void afterClass()
	{
		Reporter.log("@beforeClass",true);
	}
	@BeforeTest
	public void  beforeTest()
	{
		Reporter.log("@beforeTest",true);
	}
	@BeforeSuite
	public void beforeSuite()
	{
		Reporter.log("@beforeSuite",true);
	}
	@BeforeClass
	public void beforeClass()
	{
		Reporter.log("@beforeClass",true);
	}
}