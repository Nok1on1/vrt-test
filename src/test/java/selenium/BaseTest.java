package selenium;

import ge.tbc.testautomation.VRTeasy;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;

public class BaseTest {

  WebDriver driver;
  VRTeasy vrtEasy;

  @BeforeClass
  public void SelSetUp() {
    ChromeOptions options = buildChromeOptions();

    driver = new ChromeDriver(options);
  }


  private ChromeOptions buildChromeOptions() {
    ChromeOptions options = new ChromeOptions();
    boolean headless = false;
    String userHome = System.getProperty("user.home");

    Path snapChromium = Paths.get("/snap/bin/chromium");
    if (Files.isExecutable(snapChromium)) {
      options.setBinary(snapChromium.toString());
    }

    if (headless) {
      options.addArguments("--headless=new");
    }

    Path downloadDir = Paths.get("target").toAbsolutePath().normalize();
    try {
      Files.createDirectories(downloadDir);
    } catch (IOException e) {
      throw new RuntimeException("Failed to create download directory: " + downloadDir, e);
    }
    Map<String, Object> prefs = new HashMap<>();
    prefs.put("download.default_directory", downloadDir.toString());
    prefs.put("download.prompt_for_download", false);
    prefs.put("plugins.always_open_pdf_externally", true);
    options.setExperimentalOption("prefs", prefs);

    // These flags avoid common Linux container/CI startup failures.
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--disable-setuid-sandbox");
    options.addArguments("--disable-gpu");
    options.addArguments("--no-zygote");
    options.addArguments("--remote-debugging-port=0");
    options.addArguments("--window-size=1920,1080");
    // Snap Chromium is most stable when profile data lives under ~/snap/chromium/common.
    options.addArguments("--user-data-dir=" + userHome + "/snap/chromium/common/selenium-profile-"
        + System.nanoTime());

    return options;
  }
}
