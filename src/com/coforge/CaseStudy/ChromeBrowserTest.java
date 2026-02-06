package com.coforge.CaseStudy;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {
	public static void main(String[] args) {
		ChromeDriver Driver = new ChromeDriver();
		Driver.get("https://www.selenium.dev/downloads/");
		Driver.manage().window().maximize();

		String[] Urls = {
				"https://www.qaplayground.com/practice/top-10-best-automation-practice-website",
				" https://demoqa.com/", " https://www.saucedemo.com/", " https://the-internet.herokuapp.com/",
				" https://parabank.parasoft.com/", " https://letcode.in/", " https://phptravels.com/demo/",
				" https://uitestingplayground.com/", " https://demoqa.com/", " https://practice.expandtesting.com/",
				"https://accounts.saucelabs.com/am/XUI/#login/", "https://www.google.com/",
				"https://www.hollandandbarrett.com/", "https://www.amazon.in/" };
		
		for(String url :Urls) {
			Driver.get(url);
		}
		
		Driver.quit();

	}

}
