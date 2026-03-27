package steps;

import BaseFiles.DriverManager;
import BaseFiles.JsonWebTypeReader;
import GeneralFiles.BasePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;




public class MainSteps {

    @Given("Zara anasayfasına gidilir")
    public void goToZaraHomepage() {
        DriverManager.getDriver().get("https://www.zara.com/tr/");
    }

    @And("^\"([^\"]*)\" tıklanır$")
    public void clickElement(String key) {
        By locator = JsonWebTypeReader.getLocator(key);
        BasePage base = new BasePage();

        if (key != null && key.trim().endsWith("@AcceptCookies")) {
            // Hızlı ve sessiz cookie kapatma
            base.acceptCookies(locator);
            // (Opsiyonel) cookie kapandıktan sonra sayfanın sakinleşmesini bekletmek istersen:
            // base.waitForDocumentReady();
        } else {
            base.clickElement(locator);
        }

    }

    @And("^\"([^\"]*)\" alanına \"([^\"]*)\" yazılır$")
    public void sendKeystoElement(String jsonParameterName, String Text) {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        basePage.typeText(locator, Text);
    }

    @And("^\"([^\"]*)\" \"([^\"]*)\" tıklanır$")
    public void clickWithValue(String key, String value) {
        By locator = JsonWebTypeReader.getLocator(key);
        BasePage basePage = new BasePage();
        basePage.clickElementWithValue(locator, value);
    }

    @And("sepete gidilir")
    public void goToCart() {
        DriverManager.getDriver().get("https://www.zara.com/tr/tr/shop/cart");
    }
    @And("Ayakkabının sepette olduğunu doğrula")
    public void verifyAyakkabiInCart() {
        String expectedProduct = "RUGAN ARKASI AÇIK TOPUKLU SANDALET";
        String pageSource = DriverManager.getDriver().getPageSource();
        if (!pageSource.contains(expectedProduct)) {
            throw new AssertionError("❌ Ayakkabı bulunamadı!");
        }
        System.out.println("✅ Ayakkabı sepette bulundu.");
    }

    @And("^\"([^\"]*)\" sepette olduğunu doğrula$")
    public void verifyProductInCart(String expectedProduct) {
        // Sayfa kaynağını al
        String pageSource = DriverManager.getDriver().getPageSource();

        // Kontrol et ve logla
        if (pageSource.contains(expectedProduct)) {
            System.out.println("✅ Sepetteki ürün bulundu: " + expectedProduct);
        } else {
            throw new AssertionError("❌ Sepette '" + expectedProduct + "' bulunamadı!");
        }
    }



    @And("Ayakkabının silindiğini doğrula")
         public void deleteProductFromCartAndVerify() throws InterruptedException {
             BasePage basePage = new BasePage();

             // Ürün adının bulunduğu elementin xpath'i
             By productNameLocator = By.xpath("//h1[@data-qa-qualifier='product-detail-info-name']\n");

             List<WebElement> products = DriverManager.getDriver().findElements(productNameLocator);

             if (products.isEmpty()) {
                 System.out.println("ℹ️ Sepet zaten boştu, silinecek ürün yok.");
                 return;
             }

             WebElement productElement = products.get(0);
             String productName = productElement.getAttribute("innerText").trim(); // daha güvenli
             System.out.println("🛒 Sepette silinecek ürün bulundu: " + productName);

             // Silme butonu
             By deleteButtonLocator = By.xpath("//div[@data-qa-id='remove-order-item-unit' \n      and contains(@aria-label,'RUGAN ARKASI AÇIK TOPUKLU SANDALET')]\n");
             basePage.clickElement(deleteButtonLocator);
             System.out.println("🗑 '" + productName + "' silme butonuna tıklandı.");

             // DOM güncellenmesini bekle
             Thread.sleep(2000);

             // Sayfa kaynağından tekrar kontrol et
             String updatedPageSource = DriverManager.getDriver().getPageSource();

             if (updatedPageSource.contains(productName)) {
                 throw new AssertionError("❌ '" + productName + "' sepette hâlâ var! Silinemedi.");
             } else {
                 System.out.println("✅ '" + productName + "' başarıyla sepetten silindi.");
             }
         }

 }