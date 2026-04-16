package playwright;

import com.microsoft.playwright.options.LoadState;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DownloadAndTrackPDFTest extends BaseTest {

  @BeforeClass
  public void setUp() {
    page.navigate("https://getsamplefiles.com/sample-document-files/pdf");
  }

  @Test
  public void test1() {
    vrtEasy.downloadAndTrackPDF("playwright.pdf",
        "xpath=/html/body/main/main/div/div[2]/div/ul/li[1]/div/div[2]/a[1]", null);
  }
}
