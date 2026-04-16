package playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import ge.tbc.testautomation.VRTeasy;
import ge.tbc.testautomation.client.PlaywrightVRTClient;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

  Playwright playwright;
  Browser browser;
  Page page;

  VRTeasy vrtEasy;

  @BeforeClass
  public void BaseSetUp() {
    playwright = Playwright.create();
    browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
    page = browser.newContext(new NewContextOptions().setAcceptDownloads(true)).newPage();

    vrtEasy = new VRTeasy(new PlaywrightVRTClient(page));
  }

  @AfterClass(alwaysRun = true)
  public void BaseTearDown() {
    if (vrtEasy != null) {
      vrtEasy.stopVRT();
    }
    if (page != null) {
      page.close();
    }
    if (browser != null) {
      browser.close();
    }
    if (playwright != null) {
      playwright.close();
    }
  }
}
