import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import ge.tbc.testautomation.VRTeasy;
import ge.tbc.testautomation.client.PlaywrightVRTClient;
import io.visual_regression_tracker.sdk_java.TestRunStatus;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ScreenshotTest {

  Playwright playwright;
  Browser browser;
  Page page;

  VRTeasy vrtEasy;


  @BeforeClass
  public void setUp() {
    playwright = Playwright.create();
    browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
    page = browser.newContext().newPage();

    page.navigate("https://www.tbcbank.ge/");

    page.waitForLoadState(LoadState.NETWORKIDLE);

    vrtEasy = new VRTeasy(new PlaywrightVRTClient(page));
  }

  @Test
  public void test1() {
   vrtEasy.takeScreenshotAndTrack("tbcbank-homepage", TestRunStatus.NEW);
  }


  @AfterClass(alwaysRun = true)
  public void tearDown() {
    vrtEasy.stopVRT();

    page.close();
    browser.close();
    playwright.close();
  }
}
