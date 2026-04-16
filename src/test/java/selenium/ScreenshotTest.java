package selenium;

import ge.tbc.testautomation.VRTeasy;
import ge.tbc.testautomation.client.SeleniumVRTClient;
import io.visual_regression_tracker.sdk_java.TestRunStatus;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ScreenshotTest extends BaseTest {

  @BeforeClass
  public void setUp() {
    vrtEasy = new VRTeasy(new SeleniumVRTClient(driver));

    driver.get("https://www.tbcbank.ge/");
  }

  @Test
  public void test1() {
    try {
      Thread.sleep(3000);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }

    vrtEasy.takeScreenshotAndTrack("tbcbank-homepage", TestRunStatus.NEW);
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
