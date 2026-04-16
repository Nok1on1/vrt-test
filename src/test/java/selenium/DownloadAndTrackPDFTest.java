package selenium;

import ge.tbc.testautomation.VRTeasy;
import ge.tbc.testautomation.client.SeleniumVRTClient;
import io.visual_regression_tracker.sdk_java.TestRunStatus;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DownloadAndTrackPDFTest extends BaseTest {

  @BeforeClass
  public void setUp() {

    driver.get("https://getsamplefiles.com/sample-document-files/pdf");

    vrtEasy = new VRTeasy(new SeleniumVRTClient(driver));
  }

  @Test
  public void test1() {
    vrtEasy.downloadAndTrackPDF("Selenium.pdf",
        "/html/body/main/main/div/div[2]/div/ul/li[1]/div/div[2]/a[1]", TestRunStatus.NEW);
  }

  @AfterClass(alwaysRun = true)
  public void tearDown() {
    if (vrtEasy != null) {
      vrtEasy.stopVRT();
    }
    if (driver != null) {
      driver.quit();
    }
  }
}
