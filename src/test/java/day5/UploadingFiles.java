package day5;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class UploadingFiles {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
 
		Page page = browser.newPage();
		page.navigate("https://www.way2automation.com/way2auto_jquery/registration.php#load_box");
 
		page.locator("#register_form > fieldset:nth-child(9) > input[type=file]").setInputFiles(Paths.get("C:\\Users\\daygaikw\\OneDrive - Capgemini\\Desktop\\InterviewQ&A\\java\\interviewJavA"));
	}

}
