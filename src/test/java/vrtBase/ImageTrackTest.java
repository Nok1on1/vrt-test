package vrtBase;

import ge.tbc.testautomation.VRTBase;
import io.visual_regression_tracker.sdk_java.TestRunStatus;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.imageio.ImageIO;
import org.testng.annotations.Test;

public class ImageTrackTest {

  @Test
  public void test() throws IOException {
    VRTBase vrtBase = new VRTBase();

    vrtBase.trackImage("sample-image", Paths.get("src/main/resources/sample_image.png"),
        TestRunStatus.NEW);

    vrtBase.stopVRT();
  }
}
