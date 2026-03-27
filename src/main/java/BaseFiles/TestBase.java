package BaseFiles;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class TestBase {
    public static boolean HEADLESS=false;
    public static String BROWSER="chrome";
    public static boolean REMOTE=false;
    public static String GRIDURL="";
    public static String URL="https://www.zara.com/tr/";

    public void beforeMethod(){
        try {
            //Thread için driver yoksa oluştur
            if(DriverManager.getDriver() == null) {
                WebDriver driver = Browsers.prepareDriver();

                DriverManager.setDriver(driver); //TL ye ver

                //Genel Başlangıç Ayarları
                driver.manage().deleteAllCookies();
                driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                driver.manage().window().maximize();
            }

            DriverManager.getDriver().get(URL);

        } catch (Exception e) {
            throw new RuntimeException("Driver/ launch sırasında hata :" + e.getMessage(), e);
        }
    }


    public void afterMethod(){
        DriverManager.getDriver().quit();
    }

    public static WebDriver getDriver() {
        return DriverManager.getDriver();
    }



}