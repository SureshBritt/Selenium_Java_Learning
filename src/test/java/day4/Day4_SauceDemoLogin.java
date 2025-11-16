package day4;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.List;

public class Day4_SauceDemoLogin {
	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== 🧩 Day 4 – SauceDemo Login Automation Practice ===\n");

		// Setup WebDriver
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// 1️⃣ Open SauceDemo → enter username & password → print page title
		System.out.println("1️⃣ Open SauceDemo and perform login");
		driver.get("https://www.saucedemo.com/");

		// 3️⃣ Retrieve and print the placeholder attribute of username field
		System.out.println("\n3️⃣ Retrieve placeholder using getAttribute():");
		WebElement usernameField = driver.findElement(By.id("user-name"));
		String placeholder = usernameField.getAttribute("placeholder");
		System.out.println("Username placeholder → " + placeholder);

		WebElement username = driver.findElement(By.id("user-name"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement loginBtn = driver.findElement(By.id("login-button"));

		username.sendKeys("standard_user");
		password.sendKeys("secret_sauce");
		System.out.println("Page Title before login: " + driver.getTitle());

		// 2️⃣ Verify that login button is enabled before clicking
		System.out.println("\n2️⃣ Check if login button is enabled:");
		System.out.println("Login button enabled? " + loginBtn.isEnabled());

		// loginBtn.click();
		Thread.sleep(2000);

		// 4️⃣ Print all button texts on homepage using getText()
		System.out.println("\n4️⃣ Print all <button> texts on homepage after login:");

		driver.findElement(By.id("login-button")).click();

		Thread.sleep(2000);
		List<WebElement> buttons = driver.findElements(By.tagName("button"));
		System.out.println("Total buttons found: " + buttons.size());
		for (WebElement btn : buttons) {
			System.out.println("Button Text: " + btn.getText());
		}

		// 5️⃣ Bonus 🎯 – Logout using click() on menu → logout
		System.out.println("\n5️⃣ Bonus 🎯 – Automate Logout");
		WebElement menuBtn = driver.findElement(By.id("react-burger-menu-btn"));
		menuBtn.click();
		Thread.sleep(1000);

		WebElement logoutLink = driver.findElement(By.id("logout_sidebar_link"));
		logoutLink.click();
		Thread.sleep(2000);

		System.out.println("✅ Logout successful → Back on Login Page!");
		driver.quit();
	}
}
