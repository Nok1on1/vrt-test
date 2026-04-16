import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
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

public class PDFDownloadAndTrackPWTest {

  Playwright playwright;
  Browser browser;
  Page page;

  VRTeasy vrtEasy;


  @BeforeClass
  public void setUp() {
    playwright = Playwright.create();
    browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
    page = browser.newContext(new NewContextOptions().setAcceptDownloads(true)).newPage();

    page.navigate("https://getsamplefiles.com/sample-document-files/pdf");

    page.waitForLoadState(LoadState.NETWORKIDLE);

    vrtEasy = new VRTeasy(new PlaywrightVRTClient(page));
  }

  @Test
  public void test1() {
    vrtEasy.downloadAndTrackPDF("bandzebi2.pdf","xpath=/html/body/main/main/div/div[2]/div/ul/li[1]/div/div[2]/a[1]", null);
  }


  @AfterClass(alwaysRun = true)
  public void tearDown() {
    vrtEasy.stopVRT();

    page.close();
    browser.close();
    playwright.close();
  }
}
