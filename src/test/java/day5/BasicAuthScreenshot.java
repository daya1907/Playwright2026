package day5;

import java.nio.file.Paths;
import com.microsoft.playwright.*;

public class BasicAuthScreenshot {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false));

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setHttpCredentials("admin", "admin")
        );

        Page page = context.newPage();
        page.navigate("http://the-internet.herokuapp.com/basic_auth");

        // Capture screenshot after successful authentication
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/basicAuthSuccess.png"))
                .setFullPage(true));

        browser.close();
        playwright.close();
    }
}