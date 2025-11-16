package day5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Day5_BrowserCommands {
	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== 🧩 Day 6 – Browser Commands Practice ===\n");

		// Setup Chrome WebDriver
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// 1️⃣ Open Selenium site → print title and URL
		System.out.println("1️⃣ Open https://www.selenium.dev/");
		driver.get("https://www.selenium.dev/");
		System.out.println("Title: " + driver.getTitle());
		System.out.println("Current URL: " + driver.getCurrentUrl());

		// 2️⃣ Navigate to Amazon → print both again
		System.out.println("\n2️⃣ Navigate to https://www.amazon.com/");
		driver.navigate().to("https://www.amazon.com/");
		System.out.println("Title: " + driver.getTitle());
		System.out.println("Current URL: " + driver.getCurrentUrl());

		// 3️⃣ Use back(), forward(), refresh() in order
		System.out.println("\n3️⃣ Navigating: back → forward → refresh");
		driver.navigate().back();
		System.out.println("⬅️ Back → " + driver.getTitle());
		Thread.sleep(2000);

		driver.navigate().forward();
		System.out.println("➡️ Forward → " + driver.getTitle());
		Thread.sleep(2000);

		driver.navigate().refresh();
		System.out.println("🔁 Page refreshed successfully!");
		Thread.sleep(2000);

		// 4️⃣ Check if page source contains the word “Selenium”
		System.out.println("\n4️⃣ Checking page source for word 'Selenium':");
		String pageSource = driver.getPageSource();
		if (pageSource.contains("Selenium")) {
			System.out.println("✅ The page source contains the word 'Selenium'.");
		} else {
			System.out.println("❌ 'Selenium' not found in the source.");
		}

		// 5️⃣ Bonus 🎯 Open 3 websites sequentially → print titles of all before
		// closing
		System.out.println("\n5️⃣ Bonus 🎯 Open 3 websites sequentially & print titles:");
		String[] sites = { "https://www.google.com", "https://www.wikipedia.org", "https://www.github.com" };
		for (String site : sites) {
			driver.get(site);
			System.out.println("Title of " + site + " → " + driver.getTitle());
			Thread.sleep(1500);
		}

		System.out.println("\n✅ Practice Completed. Closing browser...");
		driver.quit();
	}
}
