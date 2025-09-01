package hook;
import com.example.factories.BrowserFactory;
import com.example.factories.PageFactory;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.ByteArrayInputStream;


public class Hook {
    static Playwright playwright;
    static Browser browser;
    static BrowserContext context;
    static Page page;
    public static PageFactory factory;
    private static final Logger logger = LoggerFactory.getLogger(Hook.class);
    @BeforeAll
    public static void beforeAll() {
        BrowserFactory.initBrowser();
        browser = BrowserFactory.getBrowser();
    }
    @AfterAll
    public static void afterAll() {
        BrowserFactory.close();
    }

    @Before
    public static void before(Scenario scenario) {

        context = browser.newContext();
        page = context.newPage();
        factory = new PageFactory(page);
        logger.info("Scenario Name {}", scenario.getName());

    }
    @After
    public static void after(Scenario scenario) {
        String result = scenario.getStatus().name();
        logger.info("Test result {}",result);
        if (scenario.isFailed()){
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            Allure.addAttachment("Failed Screenshot", new ByteArrayInputStream(screenshot));
        }
        page.close();

    }
    }



