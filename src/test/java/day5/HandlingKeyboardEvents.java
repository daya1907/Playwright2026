package day5;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandlingKeyboardEvents {

	public static void main(String[] args) throws InterruptedException {

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page = browser.newPage();
		page.navigate("https://login.yahoo.com/");

		page.locator("#username").type("daya@gmail.com");
		Thread.sleep(2000);
		page.keyboard().press("Enter");
		page.goBack();
		Thread.sleep(2000);
		
		page.goForward();
		page.locator("#username").type("daya@gmail.com");
		page.keyboard().press("Control+A");
		Thread.sleep(2000);
		page.keyboard().press("Control+X");
		Thread.sleep(2000);
		page.keyboard().press("Control+V");
		page.keyboard().press("Enter");
		page.close();
		playwright.close();
		

	}

}
