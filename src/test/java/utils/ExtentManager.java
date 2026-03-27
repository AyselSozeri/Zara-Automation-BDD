package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.util.Locale;

public class ExtentManager {
    public static ExtentReports createInstance() {

        Locale.setDefault(Locale.ENGLISH);
        //Raporun hangi pathte olacağı
        ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
        //ExtentSparkReporter ayarları (başlık+path...)
        spark.config().setReportName("Zara Automation Test Report");
        spark.config().setDocumentTitle("Zara Automation Report");
        spark.config().setTheme(Theme.STANDARD);

        // Extent ile spark ı bağlıyor
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        //System hakkında bilgiler
        extent.setSystemInfo("Project Name", "Zara Automation");
        extent.setSystemInfo("Tester Name", "Ayşegül Şahin");
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("0S", "macOS");

        return extent;
    }
}

