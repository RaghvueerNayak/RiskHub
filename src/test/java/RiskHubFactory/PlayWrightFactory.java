package RiskHubFactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Page;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Properties;
import java.io.FileInputStream;
import java.util.Locale;
import java.util.Properties;
import java.nio.file.Paths;
public class PlayWrightFactory {

    Playwright playwright;
    Browser broswer;
    BrowserContext browsercontext;
    static Page page;
    Properties properties;
    private Browser browser;

    public Page intiBrowser(Properties properties) {
        playwright = Playwright.create();

        String browserName = properties.getProperty("browser").trim();

        switch (browserName.toLowerCase()) {
            case "chromium":
                broswer = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(100));
                break;
            case "firefox":
                broswer = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(100));
                break;
            case "safari":
                broswer = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(100));
                break;
            case "chrome":
                broswer = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false).setSlowMo(100));
                break;
            case "msedge":
                broswer = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("msedge").setHeadless(false).setSlowMo(100));
                break;



        }


        browsercontext = broswer.newContext();
        page = browsercontext.newPage();
        page.navigate(properties.getProperty("baseUrl").trim());

        return page;
    }


    public Properties inti_Prop() {

        String path = "C:\\Users\\RaghuveerNayak\\IdeaProjects\\RiskHub\\Configuration\\config.properties";

        try {
            properties = new Properties();
            FileInputStream fis = new FileInputStream(path);
            properties.load(fis);

        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return properties;


    }

    /**
     * take screenshot
     *
     */

    public static String takeScreenshot() {
        String path = System.getProperty("user.dir") + "/screenshot/" + System.currentTimeMillis() + ".png";
        //getPage().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));

        byte[] buffer = page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
        String base64Path = Base64.getEncoder().encodeToString(buffer);

        return base64Path;
    }



}