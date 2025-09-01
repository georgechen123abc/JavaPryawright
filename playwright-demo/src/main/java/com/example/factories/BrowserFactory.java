package com.example.factories;
import com.microsoft.playwright.*;

import static com.example.util.ConfigReader.getProperty;


public class BrowserFactory {
    private static Browser browser;
    private static Playwright playwright;
    private static boolean headless;
    public static void initBrowser() {
        playwright = Playwright.create();
        String browserType = getProperty("browser");
        switch (browserType.toLowerCase()) {
            case "chrome":
                browser = playwright.chromium().launch(getLaunchOptions());
                break;
            case "firefox":
                browser = playwright.firefox().launch(getLaunchOptions());
                break;
            case "webkit":
                browser = playwright.webkit().launch(getLaunchOptions());
                break;
            default:
                throw new RuntimeException("Invalid browser type: " + browserType);
        }
    }
    public static Browser getBrowser() {
        return browser;
    }
    public static void close(){
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        browser = null;
        playwright = null;
    }
    private static BrowserType.LaunchOptions getLaunchOptions() {
        headless = Boolean.parseBoolean(getProperty("headless"));
        return new BrowserType.LaunchOptions().setHeadless(headless); // 你之前的逻辑
    }
    public static void main  (String[] args) {
        BrowserFactory.initBrowser();
        Browser browser = BrowserFactory.getBrowser();
        //browser.newContext().newPage().navigate("https://www.baidu.com");


    }
}
