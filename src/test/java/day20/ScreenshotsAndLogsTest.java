package day20;

//===== File: ScreenshotsAndLogsTest.java =====

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Path;

@Listeners(FailureListener.class)
public class ScreenshotsAndLogsTest extends BaseTest {

 // 1) Capture a full-page screenshot of Selenium’s homepage.
 @Test
 public void captureFullPageOfSeleniumHome() {
     driver.get("https://www.selenium.dev/");
     Path folder = ensureTestFolder("captureFullPageOfSeleniumHome");
     File shot = takeScreenshot(folder.resolve("selenium_home_fullpage").toString());
     System.out.println("✅ Full/viewport screenshot saved: " + shot.getAbsolutePath());
 }

 // 2) Capture only the logo OR footer element.
 @Test
 public void captureLogoAndFooterElement() {
     driver.get("https://www.selenium.dev/");

     // Try common selectors for the Selenium logo; fallback to footer
     WebElement logo;
     try {
         logo = driver.findElement(By.cssSelector("img[alt='Selenium'], a.navbar-brand img, .navbar-logo img"));
     } catch (Exception e) {
         logo = driver.findElement(By.cssSelector("footer")); // fallback
     }

     Path folder = ensureTestFolder("captureLogoAndFooterElement");
     File elShot = takeElementScreenshot(logo, folder.resolve("logo_or_footer").toString());
     System.out.println("✅ Element screenshot saved: " + elShot.getAbsolutePath());
 }

 // 3) Auto-capture screenshot on FAILED TestNG test (listener will do it).
 @Test
 public void failingTest_CreatesScreenshotAndLogs() {
     driver.get("https://www.selenium.dev/");
     // Intentionally wrong assertion to trigger the listener
     Assert.assertTrue(driver.getTitle().contains("This Will Fail"));
 }

 // 4) (Bonus) Fetch browser console logs and print ONLY SEVERE errors.
 @Test
 public void printSevereConsoleLogs() {
     driver.get("https://www.selenium.dev/");
     Path folder = ensureTestFolder("printSevereConsoleLogs");
     File logs = saveSevereConsoleLogs(folder.resolve("browser_severe").toString());
     System.out.println("✅ SEVERE console logs saved: " + logs.getAbsolutePath());
 }

 // 5) (Pro) Store screenshot & logs together under a timestamped folder per test.
 @Test
 public void screenshotAndLogsTogether() {
     driver.get("https://www.selenium.dev/");
     // do something that might emit console messages
     ((JavascriptExecutor) driver).executeScript("console.error('Demo SEVERE: test error from script');");

     Path folder = ensureTestFolder("screenshotAndLogsTogether");
     File shot = takeScreenshot(folder.resolve("page").toString());
     File logs = saveSevereConsoleLogs(folder.resolve("browser_severe").toString());

     System.out.println("✅ Stored together:");
     System.out.println("   - " + shot.getAbsolutePath());
     System.out.println("   - " + logs.getAbsolutePath());
 }
}
