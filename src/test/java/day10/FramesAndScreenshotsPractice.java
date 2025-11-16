package day10;// package whatever.you.want;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FramesAndScreenshotsPractice {

	private static WebDriver driver;

	public static void main(String[] args) throws Exception {

		System.out.println("=== Frames & Screenshots Practice ===\n");

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		try {
			exercise1_hyrFrames();
			exercise2_countIframes();
			exercise3_nestedFrames();
			exercise4_switchHelpersDemo();
			exercise5_screenshotsInFrameAndMain();
		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Practice completed. Browser closed.");
		}
	}

	// 1️⃣ Open HYR frames page → switch to Frame 1 → enter text → switch back and
	// print title
	private static void exercise1_hyrFrames() throws InterruptedException {
		System.out.println("1️⃣ HYR Frames – switch to Frame 1, enter text, switch back, print title");

		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

		// Switch to Frame 1 (id/name may be 'frm1' on this page)
		driver.switchTo().frame("frm2");
		WebElement textBox = driver.findElement(By.id("firstName"));
		textBox.clear();
		textBox.sendKeys("Hello from Frame 1!");
		System.out.println("Typed text inside Frame 1");

		// Switch back to main page
		driver.switchTo().defaultContent();
		System.out.println("Main page title after switching back: " + driver.getTitle());
		System.out.println("--------------------------------------------------\n");
	}

	// 2️⃣ Count total iframes on page
	private static void exercise2_countIframes() {
		System.out.println("2️⃣ Count total <iframe> tags on HYR Frames page");

		List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
		System.out.println("Total iframes found: " + iframes.size());
		System.out.println("--------------------------------------------------\n");
	}

	// 3️⃣ Handle nested frames on the-internet.herokuapp.com
	private static void exercise3_nestedFrames() {
		System.out.println("3️⃣ Handle nested frames on https://the-internet.herokuapp.com/nested_frames");

		driver.get("https://the-internet.herokuapp.com/nested_frames");

		// Top → Left
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-left");
		System.out.println("Top-Left frame text: " + driver.findElement(By.tagName("body")).getText());

		// Back to top, then Middle
		driver.switchTo().parentFrame(); // back to frame-top
		driver.switchTo().frame("frame-middle");
		System.out.println("Top-Middle frame text: " + driver.findElement(By.id("content")).getText());

		// Back to top, then Right
		driver.switchTo().parentFrame();
		driver.switchTo().frame("frame-right");
		System.out.println("Top-Right frame text: " + driver.findElement(By.tagName("body")).getText());

		// Back to main, then Bottom frame
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame-bottom");
		System.out.println("Bottom frame text: " + driver.findElement(By.tagName("body")).getText());

		// Always return to main content
		driver.switchTo().defaultContent();
		System.out.println("--------------------------------------------------\n");
	}

	// 4️⃣ Bonus – reusable switchToFrameByName() and switchToMainPage()
	private static void exercise4_switchHelpersDemo() {
		System.out.println("4️⃣ Bonus 🎯 – Demo of switchToFrameByName() & switchToMainPage()");

		driver.get("https://the-internet.herokuapp.com/nested_frames");

		switchToFrameByName("frame-top");
		switchToFrameByName("frame-left"); // now inside top-left
		System.out.println("Inside top-left via helper: " + driver.findElement(By.tagName("body")).getText());

		switchToMainPage();
		System.out.println("Back on main page? Title = " + driver.getTitle());
		System.out.println("--------------------------------------------------\n");
	}

	// Reusable helper – switch into a frame by name/id (relative to current
	// context)
	public static void switchToFrameByName(String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}

	// Reusable helper – switch back to main document
	public static void switchToMainPage() {
		driver.switchTo().defaultContent();
	}

	// 5️⃣ Pro – Capture screenshot inside frame and main page separately
	private static void exercise5_screenshotsInFrameAndMain() throws IOException, InterruptedException {
		System.out.println("5️⃣ Pro – Capture screenshots in frame and main page separately");

		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		Thread.sleep(2000);

		// Screenshot of MAIN page
		switchToMainPage();
		takeScreenshot("main_page");

		// Switch to Frame 1, type something, screenshot inside frame
		switchToFrameByName("frm2");
		WebElement textBox = driver.findElement(By.id("firstName"));
		textBox.clear();
		textBox.sendKeys("Screenshot inside Frame 2");
		takeScreenshot("frame2");

		// Back to main again (good practice)
		switchToMainPage();
		System.out.println("Screenshots saved for main page and Frame 1.");
		System.out.println("--------------------------------------------------\n");
	}

	// Generic screenshot helper – saves to ./screenshots/<name>_<timestamp>.png
	private static void takeScreenshot(String name) throws IOException {
		// Make sure directory exists
		Files.createDirectories(Paths.get("screenshots"));

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);

		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));

		String filePath = "screenshots/" + name + "_" + timestamp + ".png";
		File dest = new File(filePath);
		Files.copy(src.toPath(), dest.toPath());

		System.out.println("📸 Screenshot captured: " + dest.getAbsolutePath());
	}
}
