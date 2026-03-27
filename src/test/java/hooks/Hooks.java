package hooks;

import BaseFiles.TestBase;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.ExtentManager;
import utils.ExtentTestManager;

import java.util.Base64;

/**
 * Hooks:
 *  - Her senaryo için ThreadLocal ile ayrı ExtentTest oluşturur (paralel-safe).
 *  - Hata olduğunda SADECE Extent raporuna screenshot ekler (Cucumber'a ek yok).
 *  - Driver yaşam döngüsünü TestBase (ThreadLocal) ile yönetir.
 *  - Raporu koşu sonunda tek seferde flush eder.
 */
public class Hooks {

    // ExtentReports tek örnek (ExtentManager.createInstance() singleton olmalı)
    private static final ExtentReports extent = ExtentManager.createInstance();

    @Before
    public void setUp(Scenario scenario) {
        new TestBase().beforeMethod();

        //Senaryoya özel extent test oluşturup TL ye koy
        ExtentTest t = extent.createTest(scenario.getName());
        ExtentTestManager.set(t);
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            // Sadece Extent'e yazıyoruz (Cucumber scenario.attach KULLANMIYORUZ)
            if (scenario.isFailed()) {
                // Base64 screenshot
                byte[] bytes = ((TakesScreenshot) TestBase.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                String base64 = Base64.getEncoder().encodeToString(bytes);

                ExtentTestManager.get().fail("Scenario Failed: " + scenario.getName(),
                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
            } else {
                ExtentTestManager.get().pass("Scenario Passed: " + scenario.getName());
            }
        } catch (Throwable t) {
            // Screenshot alınamazsa raporu kırmayalım
            ExtentTest current = ExtentTestManager.get();
            if (current != null) {
                current.warning("Screenshot couldn't be attached: " + t.getMessage());
            }
        } finally {
            // 3) Driver'ı kapat + ThreadLocal temizliği
            new TestBase().afterMethod();
            ExtentTestManager.remove();
        }
    }

    @AfterAll
    public static void afterAll() {
        // Tüm senaryolar bittikten sonra raporu tek seferde yaz
        extent.flush();
    }
}