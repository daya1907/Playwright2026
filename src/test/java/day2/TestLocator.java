package day2;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.TypeOptions;
import com.microsoft.playwright.Playwright;

public class TestLocator {

	public static void main(String[] args) throws InterruptedException {

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page = browser.newPage();
		page.navigate("https://tutorialsninja.com/demo/");
		System.out.println(page.title());
		Thread.sleep(2000);

		// page.locator("#search > input").type("Iphone");

		page.type("#search > input", "NewIphonemodel", new TypeOptions().setDelay(100));
		Thread.sleep(5000);
		page.close();
		playwright.close();
		page.click("#search button");

	}

}
                                                                                                                                                                                                                                                                                                                                                                                                       