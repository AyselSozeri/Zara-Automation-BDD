package GeneralFiles;

import BaseFiles.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.List;

public class BasePage {
    WebDriver driver = null;

    public BasePage() {
        driver = DriverManager.getDriver();
    }

    // ---------- WAIT HELPERS ----------

    public WebElement waitUntilClickable(By locator) {
        try {
            Wait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(30))
                    .pollingEvery(Duration.ofMillis(500))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class)
                    .ignoring(ElementClickInterceptedException.class);
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            throw new RuntimeException("Clickable beklenirken hata: " + locator + " -> " + e.getMessage(), e);
        }
    }

    public WebElement waitUntilVisible(By locator) {
        try {
            Wait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(30))
                    .pollingEvery(Duration.ofMillis(500))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            throw new RuntimeException("Visible beklenirken hata: " + locator + " -> " + e.getMessage(), e);
        }
    }

    // ---------- STATE/QUERY HELPERS ----------

    public boolean isElementPresent(By locator) {
        try {
            return driver.findElements(locator).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementDisplayed(By locator) {
        try {
            WebElement el = driver.findElement(locator);
            return el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ---------- ACTION HELPERS ----------

    public void clickElement(By locator) {
        try {
            waitUntilClickable(locator).click();
        } catch (Exception e) {
            // son çare: JS click
            try {
                clickWithJS(locator);
            } catch (Exception ignored) {
                throw new RuntimeException("Tıklama başarısız: " + locator + " -> " + e.getMessage(), e);
            }
        }
    }

    public void acceptCookies(By locator) {
        try {
            // DOM’a düştüyse beklemeden JS ile kapat
            if (isElementPresent(locator)) {
                WebElement el = driver.findElement(locator);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
            }
        } catch (Exception ignored) {
            // hiç hata fırlatma, sessiz geç
        }
    }
    public void waitForDocumentReady() {
        try {
            new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(10))
                    .pollingEvery(Duration.ofMillis(200))
                    .until(d -> ((JavascriptExecutor) d)
                            .executeScript("return document.readyState").equals("complete"));
        } catch (Exception ignored) {}
    }


    /** Bir locator ile dönen liste içinden text’i eşleşen elemana tıkla (örn. beden 38) */
    public void clickElementWithValue(By listLocator, String value) {
        // önce liste görünsün
        waitUntilVisible(listLocator);
        List<WebElement> elements = driver.findElements(listLocator);
        for (WebElement el : elements) {
            String t = el.getText() == null ? "" : el.getText().trim();
            if (t.equals(value) || t.equalsIgnoreCase(value)) {
                try {
                    el.click();
                } catch (Exception ex) {
                    // tıklanamazsa JS ile dene
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
                }
                return;
            }
        }
        throw new NoSuchElementException("Listede '" + value + "' değerine tıklanacak öğe bulunamadı. Locator: " + listLocator);
    }

    public void scrollDown(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        } catch (Exception e) {
            throw new RuntimeException("Scroll başarısız: " + locator + " -> " + e.getMessage(), e);
        }
    }



    /** Hızlı yazma (mevcut davranış) */
    public void typeText(By locator, String text) {
        try {
            WebElement el = waitUntilVisible(locator);
            el.clear();
            el.sendKeys(text);
        } catch (Exception e) {
            throw new RuntimeException("Yazı yazma başarısız: " + locator + " -> " + e.getMessage(), e);
        }
    }

    public String getText(By locator) {
        try {
            return waitUntilVisible(locator).getText();
        } catch (Exception e) {
            throw new RuntimeException("Metin alınamadı: " + locator + " -> " + e.getMessage(), e);
        }
    }

    public void clickWithJS(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void scrollAndClickWithJS(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,250);");
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            Thread.sleep(300);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            throw new RuntimeException("JS + scroll click başarısız: " + locator + " -> " + e.getMessage(), e);
        }
    }
}
