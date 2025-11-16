package day11;

//package whatever.you.want;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class WindowsAndTabsPractice {

	private static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== Window & Tab Handling Practice ===\n");

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		try {
			exercise1_and_2_windows();
			exercise3_jsNewTabs();
			exercise4_switchByTitleDemo();
			exercise5_socialLoginScenario(); // template-style demo

		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Practice completed. Browser closed.");
		}
	}

	// 1️⃣ & 2️⃣ – Click “Click Here”, print titles, close child, switch back &
	// verify
	private static void exercise1_and_2_windows() throws InterruptedException {
		System.out.println("1️⃣ & 2️⃣ – Handle windows on the-internet.herokuapp.com/windows");

		driver.get("https://the-internet.herokuapp.com/windows");

		String mainWindow = driver.getWindowHandle();
		System.out.println("Main window title: " + driver.getTitle());

		driver.findElement(By.linkText("Click Here")).click();
		Thread.sleep(1000);

		Set<String> allHandles = driver.getWindowHandles();
		String childWindow = null;

		for (String handle : allHandles) {
			if (!handle.equals(mainWindow)) {
				childWindow = handle;
				driver.switchTo().window(childWindow);
				System.out.println("Child window title: " + driver.getTitle());
			}
		}

		// Close only child window
		if (childWindow != null) {
			driver.close();
			System.out.println("Child window closed.");
		}

		// Switch back to main and verify title
		driver.switchTo().window(mainWindow);
		System.out.println("Back to main window. Title: " + driver.getTitle());
		System.out.println("--------------------------------------------------\n");
	}

	// 3️⃣ – Use JS to open 2 new tabs and print all tab titles
	private static void exercise3_jsNewTabs() throws InterruptedException {
		System.out.println("3️⃣ – Open 2 new tabs via JS and print all titles");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Open two new tabs with specific URLs
		js.executeScript("window.open('https://www.google.com','_blank');");
		js.executeScript("window.open('https://www.bing.com','_blank');");
		Thread.sleep(2000);

		Set<String> handles = driver.getWindowHandles();
		System.out.println("Total windows/tabs now: " + handles.size());

		for (String handle : handles) {
			driver.switchTo().window(handle);
			System.out.println("Handle: " + handle + " | Title: " + driver.getTitle());
		}
		System.out.println("--------------------------------------------------\n");
	}

	// 4️⃣ – Bonus: demo of switchToWindowByTitle(String expectedTitle)
	private static void exercise4_switchByTitleDemo() {
		System.out.println("4️⃣ Bonus 🎯 – Demo of switchToWindowByTitle()");

		// Try switching to the Google tab by title (partial match allowed)
		boolean switched = switchToWindowByTitle("Google");
		System.out.println("Switched to window containing title 'Google'? " + switched);
		if (switched) {
			System.out.println("Current title: " + driver.getTitle());
		}

		System.out.println("--------------------------------------------------\n");
	}

	/**
	 * Reusable helper. Loops over all window handles, switches to each, and checks
	 * the title. Returns true if a matching window was found and switched to.
	 */
	public static boolean switchToWindowByTitle(String expectedTitle) {
		Set<String> handles = driver.getWindowHandles();
		for (String handle : handles) {
			driver.switchTo().window(handle);
			String title = driver.getTitle();
			if (title.equals(expectedTitle) || title.contains(expectedTitle)) {
				return true;
			}
		}
		return false;
	}

	// 5️⃣ – Pro: social-login style scenario (template demo)
	private static void exercise5_socialLoginScenario() throws InterruptedException {
		System.out.println("5️⃣ Pro – Social login opens new window (template)");

		// 🔧 Replace this with your real app under test
		driver.get("https://example.com");
		String mainWindow = driver.getWindowHandle();

		// 🔧 Replace locator below with the actual social login icon (e.g.,
		// Google/Facebook button)
		// Example: By.cssSelector(".btn-google-login") or
		// By.xpath("//button[contains(@class,'google-login')]")
		By socialLoginIcon = By.cssSelector("a.social-login-google"); // placeholder

		System.out.println("👉 This is a template. Update URL & locator to match your app.");

		try {
			WebElement socialBtn = driver.findElement(socialLoginIcon);
			socialBtn.click();
		} catch (NoSuchElementException e) {
			System.out.println("⚠️ Social login element not found (placeholder locator).");
			System.out.println("   Update 'socialLoginIcon' to match your real page.");
			System.out.println("--------------------------------------------------\n");
			return;
		}

		// Wait briefly for new window to open
		Thread.sleep(2000);

		// Find the new window handle
		String childWindow = null;
		for (String handle : driver.getWindowHandles()) {
			if (!handle.equals(mainWindow)) {
				childWindow = handle;
				break;
			}
		}

		if (childWindow == null) {
			System.out.println("⚠️ No new window detected after clicking social login.");
			System.out.println("--------------------------------------------------\n");
			return;
		}

		// Switch to social login window
		driver.switchTo().window(childWindow);
		System.out.println("Switched to social login window. Title: " + driver.getTitle());
		System.out.println("URL: " + driver.getCurrentUrl());

		// ✅ Perform some verification here (title/URL contains Google, Facebook, etc.)
		// Example:
		// if (driver.getCurrentUrl().contains("accounts.google.com")) { ... }

		// Close social window and return to main
		driver.close();
		System.out.println("Closed social login window.");

		driver.switchTo().window(mainWindow);
		System.out.println("Back to main app window. Title: " + driver.getTitle());
		System.out.println("--------------------------------------------------\n");
	}
}
