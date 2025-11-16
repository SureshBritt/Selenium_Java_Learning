package day7; // <-- change or remove package as needed

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class Day7_Waits_StaleElementPractice {

	private static WebDriver driver;
	private static WebDriverWait wait;

	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== Advanced Waits & StaleElement Practice ===\n");

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		// global explicit wait helper
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		try {
			exercise1_dynamicLoading2();
			exercise2_dynamicControls();
			exercise3_triggerStaleElement();
			exercise4_clickWhenReadyDemo();
			exercise5_retryClickDemo();

		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Done. Browser closed.");
		}
	}

	// 1️⃣ Exercise 1 – explicit wait on /dynamic_loading/2
	private static void exercise1_dynamicLoading2() {
		System.out.println("1️⃣ Exercise 1 – Wait until 'Hello World!' appears (dynamic_loading/2)");

		driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

		// Click Start
		driver.findElement(By.cssSelector("#start button")).click();

		// Wait for Hello World text
		By helloTextLocator = By.cssSelector("#finish h4");
		WebElement hello = wait.until(ExpectedConditions.visibilityOfElementLocated(helloTextLocator));

		System.out.println("Text appeared: " + hello.getText());
		System.out.println("-------------------------------------\n");
	}

	// 2️⃣ Exercise 2 – handle removal and addition of checkbox
	private static void exercise2_dynamicControls() {
		System.out.println("2️⃣ Exercise 2 – Handle removal and addition of checkbox (dynamic_controls)");

		driver.get("https://the-internet.herokuapp.com/dynamic_controls");

		By btnLocator = By.cssSelector("#checkbox-example button");
		By checkboxLocator = By.id("checkbox");
		By messageLocator = By.id("message");

		// Remove checkbox
		System.out.println("Clicking 'Remove'...");
		driver.findElement(btnLocator).click();

		// Wait for checkbox to disappear
		wait.until(ExpectedConditions.invisibilityOfElementLocated(checkboxLocator));
		WebElement msgAfterRemove = wait.until(ExpectedConditions.visibilityOfElementLocated(messageLocator));
		System.out.println("After remove message: " + msgAfterRemove.getText());

		// Add checkbox
		System.out.println("Clicking 'Add'...");
		driver.findElement(btnLocator).click();

		// Wait for checkbox to reappear
		WebElement checkboxBack = wait.until(ExpectedConditions.visibilityOfElementLocated(checkboxLocator));
		WebElement msgAfterAdd = wait.until(ExpectedConditions.visibilityOfElementLocated(messageLocator));
		System.out.println("Checkbox displayed again? " + checkboxBack.isDisplayed());
		System.out.println("After add message: " + msgAfterAdd.getText());
		System.out.println("-------------------------------------\n");
	}

	// 3️⃣ Exercise 3 – trigger StaleElementReferenceException
	private static void exercise3_triggerStaleElement() {
		System.out.println("3️⃣ Exercise 3 – Trigger StaleElementReferenceException by refresh");

		driver.get("https://the-internet.herokuapp.com/dynamic_controls");

		// Find element
		WebElement removeButton = driver.findElement(By.cssSelector("#checkbox-example button"));
		System.out.println("Found button text: " + removeButton.getText());

		// Refresh page (DOM is recreated, element becomes stale)
		driver.navigate().refresh();

		try {
			// Access old reference -> should throw StaleElementReferenceException
			System.out.println("Trying to use old WebElement after refresh: " + removeButton.getText());
		} catch (StaleElementReferenceException e) {
			System.out.println("✅ Caught StaleElementReferenceException as expected!");
		}

		System.out.println("-------------------------------------\n");
	}

	// 4️⃣ Exercise 4 (Bonus) – reusable clickWhenReady(By locator)
	private static void exercise4_clickWhenReadyDemo() {
		System.out.println("4️⃣ Exercise 4 (Bonus) – Demo of clickWhenReady(By locator)");

		driver.get("https://the-internet.herokuapp.com/dynamic_controls");

		By removeBtn = By.cssSelector("#checkbox-example button");
		clickWhenReady(removeBtn);

		System.out.println("clickWhenReady() clicked the Remove/Add button successfully.");
		System.out.println("-------------------------------------\n");
	}

	// Reusable helper (Bonus)
	public static void clickWhenReady(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.click();
	}

	// 5️⃣ Exercise 5 (Pro) – retry logic for stale elements
	private static void exercise5_retryClickDemo() {
		System.out.println("5️⃣ Exercise 5 (Pro) – Retry click up to 3 times if element becomes stale");

		driver.get("https://the-internet.herokuapp.com/dynamic_controls");

		By removeBtn = By.cssSelector("#checkbox-example button");

		// Example: sometimes page may reload or DOM may change; we simulate retry
		// logic.
		clickWithRetry(removeBtn, 3);

		System.out.println("-------------------------------------\n");
	}

	// Pro helper: retry click if StaleElementReferenceException occurs
	public static void clickWithRetry(By locator, int maxAttempts) {
		int attempts = 0;
		while (attempts < maxAttempts) {
			try {
				attempts++;
				System.out.println("Attempt #" + attempts + " to click element: " + locator);
				WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
				element.click();
				System.out.println("✅ Click succeeded on attempt #" + attempts);
				return; // success → exit method
			} catch (StaleElementReferenceException e) {
				System.out.println("⚠️ StaleElementReferenceException on attempt #" + attempts);
				if (attempts == maxAttempts) {
					System.out.println("❌ Failed after " + maxAttempts + " attempts due to stale element.");
				}
			} catch (TimeoutException e) {
				System.out.println("⏰ Timeout waiting for element on attempt #" + attempts);
				if (attempts == maxAttempts) {
					System.out.println("❌ Failed after " + maxAttempts + " attempts due to timeout.");
				}
			}
		}
	}
}
