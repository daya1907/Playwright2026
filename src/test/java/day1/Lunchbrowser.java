package day1;

import java.awt.Dimension;
import java.awt.Toolkit;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Lunchbrowser {

	public static void main(String[] args) throws InterruptedException {

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		double width = screenSize.getWidth();
		double height = screenSize.getHeight();
		
		System.out.println(width+"---"+height);
		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
 
		BrowserContext browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize((int)width, (int)height));
		Page page = browserContext.newPage();
		page.navigate("https://tutorialsninja.com/demo/index.php?route=account/register");
		System.out.println("Page title before registration: " + page.title());

		// Build test user details (use timestamp to avoid duplicate email collisions)
		String firstName = "John";
		String lastName = "Doe";
		String email = "john" + System.currentTimeMillis() + "@example.com";
		String telephone = "1234567890";
		String password = "P@ssw0rd123";

		// Fill the registration form - selector IDs used by the tutorialsninja demo
		page.fill("#input-firstname", firstName);
		page.fill("#input-lastname", lastName);
		page.fill("#input-email", email);
		page.fill("#input-telephone", telephone);
		page.fill("#input-password", password);
		page.fill("#input-confirm", password);

		// If there's a newsletter radio you can choose; try to select "No" safely (optional)
		try {
			page.click("input[name='newsletter'][value='0']");
		} catch (Exception e) {
			// ignore if selector not found
		}

		// Agree to privacy policy / terms (checkbox)
		try {
			page.check("input[name='agree']");
		} catch (Exception e) {
			// fallback to clicking if check isn't supported
			try { page.click("input[name='agree']"); } catch (Exception ex) { }
		}

		// Submit the form (Continue button)
		try {
			page.click("input[type='submit'][value='Continue']");
		} catch (Exception e) {
			// fallback: click any button with text 'Continue'
			page.click("button:has-text(\"Continue\")", new Page.ClickOptions().setTimeout(5000));
		}

		// Wait for the success heading and print result
		try {
			page.waitForSelector("div#content h1", new Page.WaitForSelectorOptions().setTimeout(10000));
			String resultHeading = page.textContent("div#content h1");
			System.out.println("Registration result heading: " + resultHeading);
		} catch (Exception e) {
			System.out.println("Could not find success heading after submit. Current title: " + page.title());
		}

		// Cleanup
		Thread.sleep(2000);
		browserContext.close();
		browser.close();
		playwright.close();
	}

}
