package day7;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser;

public class TestBrowser {

	public static void main(String[] args) {
		
		// Playwright: create, launch browser (visible), open a page
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://www.google.com");

		// Type "hello automation" into Google's search box and submit
		page.type("//*[@id=\"APjFqb\"]", "hello automation");
		page.press("input[name='q']", "Enter");

		// Wait for results to load (simple wait for a result title) and print the page title
		page.waitForSelector("h3");
		System.out.println("Title of the page : " + page.title());

		// Close Playwright and the browser
		playwright.close();
	}

}
