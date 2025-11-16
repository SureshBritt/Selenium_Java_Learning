package day8; // change or remove package as you like

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class DropdownPractice {
	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== 🧩 Dropdown & Suggestions Practice ===\n");

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		try {
			// 1️⃣ Open HYR dropdown page → select “Java”, “Dot Net”, “Python”
			System.out.println("1️⃣ Open HYR dropdown page and select options");
			driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
			Thread.sleep(2000); // small pause to see page

			// Assuming Course Name select has id 'course' (adjust if needed)
			WebElement courseDropdown = driver.findElement(By.id("course"));
			Select courseSelect = new Select(courseDropdown);

			courseSelect.selectByVisibleText("Java");
			System.out.println("Selected: Java");
			Thread.sleep(1000);

			courseSelect.selectByVisibleText("Dot Net");
			System.out.println("Selected: Dot Net");
			Thread.sleep(1000);

			courseSelect.selectByVisibleText("Python");
			System.out.println("Selected: Python");
			Thread.sleep(1000);

			// 2️⃣ Get all dropdown options and print them
			System.out.println("\n2️⃣ All options in Course Name dropdown:");
			List<WebElement> courseOptions = courseSelect.getOptions();
			for (WebElement opt : courseOptions) {
				System.out.println("- " + opt.getText());
			}

			// 3️⃣ Verify if dropdown is multi-select using isMultiple()
			System.out.println("\n3️⃣ Check if Course Name dropdown is multi-select:");
			System.out.println("isMultiple() = " + courseSelect.isMultiple());

			// For Bonus we’ll use the IDE Name dropdown (multi-select on this page)
			// Assuming IDE dropdown has id 'ide' (adjust id if page changed)
			WebElement ideDropdown = driver.findElement(By.id("ide"));
			Select ideSelect = new Select(ideDropdown);
			System.out.println("IDE dropdown isMultiple() = " + ideSelect.isMultiple());

			// 4️⃣ Bonus 🎯 – Deselect all options and print count before & after
			System.out.println("\n4️⃣ Bonus 🎯 – Select some IDEs, then deselectAll()");
			ideSelect.selectByVisibleText("Eclipse");
			ideSelect.selectByVisibleText("IntelliJ IDEA");
			ideSelect.selectByVisibleText("Visual Studio");

			List<WebElement> selectedBefore = ideSelect.getAllSelectedOptions();
			System.out.println("Selected (before deselect): " + selectedBefore.size());
			for (WebElement opt : selectedBefore) {
				System.out.println("  * " + opt.getText());
			}

			ideSelect.deselectAll();
			List<WebElement> selectedAfter = ideSelect.getAllSelectedOptions();
			System.out.println("Selected (after deselectAll): " + selectedAfter.size());

			// 5️⃣ Pro – Handle Google search suggestion dropdown dynamically using XPath
			System.out.println("\n5️⃣ Pro – Handle Google search suggestions dynamically");
			driver.get("https://www.google.com/");
			Thread.sleep(2000);

			// Accept cookies / consent if popup appears (best-effort – ignore if not found)
			try {
				WebElement agreeBtn = driver
						.findElement(By.xpath("//button//div[text()='I agree' or text()='Accept all']"));
				agreeBtn.click();
				Thread.sleep(1000);
			} catch (NoSuchElementException ignored) {
			}

			WebElement searchBox = driver.findElement(By.name("q"));
			searchBox.sendKeys("selenium");
			Thread.sleep(1000); // give suggestions time to appear

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Suggestions: XPath may vary, this works in most standard UIs
			List<WebElement> suggestions = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@role='listbox']/li")));

			System.out.println("Suggestions for 'selenium':");
			for (WebElement sug : suggestions) {
				String text = sug.getText();
				if (!text.isBlank()) {
					System.out.println(" - " + text);
				}
			}

			// Example: click the first non-empty suggestion
			for (WebElement sug : suggestions) {
				if (!sug.getText().isBlank()) {
					System.out.println("Clicking suggestion: " + sug.getText());
					sug.click();
					break;
				}
			}

			Thread.sleep(3000);
			System.out.println("Page title after clicking suggestion: " + driver.getTitle());

		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Practice completed. Browser closed.");
		}
	}
}
