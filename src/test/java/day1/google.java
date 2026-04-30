package day1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class google {

	public static void main(String[] args) {
		// Create Playwright instance and launch a headless Chromium browser
		try (Playwright playwright = Playwright.create()) {
			Browser browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(true));

			Page page = browser.newPage();
			page.navigate("https://www.google.com");

			String title = page.title();
			System.out.println("Page title: " + title);

			if ("Google".equals(title)) {
				System.out.println("Title check passed.");
			} else {
				System.err.println("Title check failed. Expected 'Google' but got: " + title);
			}

			browser.close();
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	}

}
