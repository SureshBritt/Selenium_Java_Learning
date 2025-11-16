package day9;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsAndModalsPractice {

	private static WebDriver driver;
	private static WebDriverWait wait;

	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== 🧩 Alerts & Modals Practice ===\n");

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			exercise1_and_2_handleAllAlerts();
			exercise3_tryCatchAlert();
			exercise4_handleAlertMethodDemo();
			exercise5_bootstrapModalDemo();
		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Practice completed. Browser closed.");
		}
	}

	// 1 & 2️⃣ – Handle Alert, Confirm, Prompt + print text + verify result messages
	private static void exercise1_and_2_handleAllAlerts() throws InterruptedException {
		System.out.println("1️⃣ & 2️⃣ Handle all 3 alert types + verify messages");

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(1000);

		// Simple Alert
		WebElement jsAlertBtn = driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
		jsAlertBtn.click();

		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println("Simple Alert text: " + alert.getText());
		alert.accept(); // OK
		System.out.println("Result after JS Alert: " + driver.findElement(By.id("result")).getText());

		// Confirm Alert
		WebElement jsConfirmBtn = driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));
		jsConfirmBtn.click();

		Alert confirm = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println("Confirm Alert text: " + confirm.getText());
		confirm.dismiss(); // Cancel
		System.out.println("Result after JS Confirm (Cancel): " + driver.findElement(By.id("result")).getText());

		// Prompt Alert
		WebElement jsPromptBtn = driver.findElement(By.xpath("//button[text()='Click for JS Prompt']"));
		jsPromptBtn.click();

		Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println("Prompt Alert text: " + prompt.getText());
		String inputText = "Selenium Rocks!";
		prompt.sendKeys(inputText);
		prompt.accept();

		String promptResult = driver.findElement(By.id("result")).getText();
		System.out.println("Result after JS Prompt: " + promptResult);

		System.out.println("-------------------------------------------------\n");
	}

	// 3️⃣ – Handle an alert with try–catch (may or may not appear)
	private static void exercise3_tryCatchAlert() {
		System.out.println("3️⃣ Handle alert using try-catch when it may/may not appear");

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		// Example: we will NOT click any button, then try to switch to alert
		// to show how to safely handle the “maybe alert” case.
		try {
			Alert maybeAlert = driver.switchTo().alert();
			System.out.println("Alert was present! Text: " + maybeAlert.getText());
			maybeAlert.accept();
		} catch (NoAlertPresentException e) {
			System.out.println("No alert present – handled safely with try-catch.");
		}

		System.out.println("-------------------------------------------------\n");
	}

	// 4️⃣ – Bonus: reusable handleAlert(String action) method
	private static void exercise4_handleAlertMethodDemo() throws InterruptedException {
		System.out.println("4️⃣ Bonus 🎯 – Demo of handleAlert(String action)");

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(1000);

		// Trigger a confirm alert
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

		handleAlert("accept");
		System.out.println("Result after handleAlert(\"accept\"): " + driver.findElement(By.id("result")).getText());

		// Trigger again and dismiss
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		handleAlert("dismiss");
		System.out.println("Result after handleAlert(\"dismiss\"): " + driver.findElement(By.id("result")).getText());

		System.out.println("-------------------------------------------------\n");
	}

	/**
	 * Reusable alert handler. action = "accept" → OK, anything else → Dismiss
	 */
	public static void handleAlert(String action) {
		try {
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			System.out.println("handleAlert() – Alert text: " + alert.getText());
			if ("accept".equalsIgnoreCase(action)) {
				alert.accept();
			} else {
				alert.dismiss();
			}
		} catch (TimeoutException | NoAlertPresentException e) {
			System.out.println("handleAlert() – No alert found within wait time.");
		}
	}

	// 5️⃣ – Pro: handle a Bootstrap modal on getbootstrap.com
	private static void exercise5_bootstrapModalDemo() throws InterruptedException {
		System.out.println("5️⃣ Pro – Web-based modal popup (Bootstrap modal)");

		// Navigate directly to a modal example (Bootstrap 5 docs)
		driver.get("https://getbootstrap.com/docs/5.0/components/modal/");
		Thread.sleep(2000);

		// Scroll a bit so modal button is in view (optional)
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");

		// Locate & click the first "Live demo" / "Launch demo modal" button
		// (button with data-bs-toggle='modal')
		WebElement launchModalBtn = driver.findElement(By.xpath("(//button[@data-bs-toggle='modal'])[1]"));
		launchModalBtn.click();

		// Wait for modal to be visible
		By modalLocator = By.cssSelector(".modal.show");
		wait.until(ExpectedConditions.visibilityOfElementLocated(modalLocator));

		WebElement modal = driver.findElement(modalLocator);
		String modalTitle = modal.findElement(By.className("modal-title")).getText();
		String modalBody = modal.findElement(By.className("modal-body")).getText();

		System.out.println("Modal Title: " + modalTitle);
		System.out.println("Modal Body: " + modalBody);

		// Close modal via button (e.g., "Close" or "×" button)
		WebElement closeBtn = modal.findElement(By.xpath(".//button[@data-bs-dismiss='modal']"));
		closeBtn.click();

		// Wait for modal to disappear
		wait.until(ExpectedConditions.invisibilityOfElementLocated(modalLocator));
		System.out.println("Modal closed successfully ✅");
		System.out.println("-------------------------------------------------\n");
	}
}
