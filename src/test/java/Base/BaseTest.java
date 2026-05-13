package Base;

import Pages.LoginPage;
import Utilities.BrowserFactory;
import Utilities.Screenshots;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseTest {
    protected BrowserFactory browserFactory;
    protected WebDriver driver;
    protected LoginPage loginPage;

    public final String url = "https://khulebusa-enterprise.vercel.app/";
    public final String browserChoice = "chrome";
    public Screenshots screenshots;

    @BeforeTest
    public void setUp() {
        browserFactory = new BrowserFactory();
        screenshots = new Screenshots();
        driver = BrowserFactory.startBrowser(browserChoice, url);

    }

    /*
    @AfterTest
     public void tearDown() {
         if (driver != null) {
             browserFactory.closeBrowser();
         }
     }
     */
}
