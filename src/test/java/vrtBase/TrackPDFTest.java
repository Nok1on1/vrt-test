package vrtBase;

import ge.tbc.testautomation.VRTBase;
import java.nio.file.Paths;
import org.testng.annotations.Test;

public class TrackPDFTest {

  @Test
  public void test() {
    VRTBase vrtEasy = new VRTBase();

    vrtEasy.trackPDF(Paths.get("src/main/resources/sample-5-page-pdf-a4-size.pdf"), null);

    vrtEasy.stopVRT();
  }
}
