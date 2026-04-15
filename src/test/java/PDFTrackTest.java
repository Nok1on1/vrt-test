import ge.tbc.testautomation.VRTeasy;
import ge.tbc.testautomation.client.PlaywrightVRTClient;
import io.visual_regression_tracker.sdk_java.TestRunStatus;
import java.nio.file.Paths;
import org.testng.annotations.Test;

public class PDFTrackTest {
  @Test
  public void test(){
    VRTeasy vrtEasy = new VRTeasy(new PlaywrightVRTClient(null));
    vrtEasy.trackPDF(Paths.get("sample-5-page-pdf-a4-size.pdf"), null);
    vrtEasy.stopVRT();
  }

}
