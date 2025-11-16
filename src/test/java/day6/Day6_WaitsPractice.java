package day6;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.NoSuchElementException;
import java.util.function.Function;

public class Day6_WaitsPractice {
	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== 🧠 Day 6 – Waits (Implicit, Explicit, Fluent) Practice ===\n");

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		try {
			// 1️⃣ Exercise 1 – Implicit wait + login on SauceDemo
			System.out.println("1️⃣ Implicit wait (10s) + login on SauceDemo");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // implicit wait

			driver.get("https://www.saucedemo.com/");

			WebElement username = driver.findElement(By.id("user-name"));
			WebElement password = driver.findElement(By.id("password"));
			WebElement loginBtn = driver.findElement(By.id("login-button"));

			username.sendKeys("standard_user");
			password.sendKeys("secret_sauce");
			loginBtn.click();
			System.out.println("Logged in, current title: " + driver.getTitle());

			// 2️⃣ Exercise 2 – Explicit wait for "Add to cart" button to be clickable
			System.out.println("\n2️⃣ Explicit wait for 'Add to cart' button to be clickable");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement addToCartBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack")));
			System.out.println("Add to cart button clickable? " + addToCartBtn.isEnabled());
			addToCartBtn.click();
			System.out.println("Clicked 'Add to cart' for Sauce Labs Backpack ✅");

			// 3️⃣ Exercise 3 – Explicit wait for “Hello World!” on dynamic loading page
			System.out.println("\n3️⃣ Explicit wait for 'Hello World!' text on dynamic loading");
			driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

			WebElement startBtn = driver.findElement(By.cssSelector("#start button"));
			startBtn.click();

			WebDriverWait helloWait = new WebDriverWait(driver, Duration.ofSeconds(15));
			WebElement helloText = helloWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish h4")));
			System.out.println("Text after loading: " + helloText.getText());

			// 4️⃣ Exercise 4 (Bonus) – FluentWait polling every 2 seconds for element
			// visibility
			System.out.println("\n4️⃣ Bonus 🎯 – FluentWait polling every 2s for visibility");

			driver.navigate().refresh(); // reset the page
			Thread.sleep(1000);
			driver.findElement(By.cssSelector("#start button")).click();

			Wait<WebDriver> fluentWait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(20))
					.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class)
					.ignoring(StaleElementReferenceException.class);

			WebElement fluentHello = fluentWait.until(new Function<WebDriver, WebElement>() {
				@Override
				public WebElement apply(WebDriver drv) {
					WebElement el = drv.findElement(By.cssSelector("#finish h4"));
					if (el.isDisplayed()) {
						return el;
					}
					return null;
				}
			});

			System.out.println("FluentWait got text: " + fluentHello.getText());

			// 5️⃣ Exercise 5 (Pro) – Combine implicit + explicit wait and log timestamps
			System.out.println("\n5️⃣ Pro – Combine implicit + explicit wait with timestamps");
			// (Not recommended in real projects to mix them, but good for learning.)

			driver.get("https://www.saucedemo.com/");
			// implicit is still set from earlier (10s)
			WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));

			LocalDateTime beforeWait = LocalDateTime.now();
			System.out.println("⏱ Before explicit wait: " + beforeWait);

			WebElement userField = explicitWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));

			LocalDateTime afterWait = LocalDateTime.now();
			System.out.println("⏱ After explicit wait: " + afterWait);

			long millis = ChronoUnit.MILLIS.between(beforeWait, afterWait);
			System.out.println("🧮 Explicit wait duration (approx): " + millis + " ms");
			System.out.println("Username field displayed? " + userField.isDisplayed());

		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Test finished. Browser closed.");
		}
	}
}
