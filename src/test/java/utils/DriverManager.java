package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {
    //Her thread e özel WebDriver oluşturmak için Thread Local kullanıyoruz
    private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (TL_DRIVER.get() == null) { //Thread için driver yoksa
            TL_DRIVER.set(createDriver()); //Driver oluşturulur
        }
        return TL_DRIVER.get();
        }

        public static void quitDriver() {
        WebDriver driver = TL_DRIVER.get();
        if (driver != null) {
        try {
            driver.quit();
        } finally {
            TL_DRIVER.remove(); //Thread Local referansını temizler
        }
        }

    }
    private static WebDriver createDriver() {
        WebDriverManager.chromedriver().setup();

        //Chrome Default ayarları
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");

        return new ChromeDriver(options);
    }
}
