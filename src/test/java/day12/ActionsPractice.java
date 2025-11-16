package day12;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class ActionsPractice {

	private static WebDriver driver;
	private static Actions actions;

	public static void main(String[] args) throws Exception {

		System.out.println("=== Mouse & Keyboard Actions Practice ===");

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		actions = new Actions(driver);

		try {
			exercise1_hoverBrowserStackProducts();
			exercise2_dragAndDropJQueryUI();
			exercise3_rightClickContextMenu();
			exercise4_doubleClickChangeColor();
			exercise5_keyboardShortcutsCopyPaste();
		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Practice completed. Browser closed.");
		}
	}

	// 1️⃣ Hover on BrowserStack “Products” menu
	private static void exercise1_hoverBrowserStackProducts() throws InterruptedException {
		System.out.println("\n1️⃣ Mouse hover on BrowserStack 'Products' menu");

		driver.get("https://www.browserstack.com/");

		// Locator may change over time – inspect & adjust if needed
		WebElement productsMenu = driver.findElement(By.xpath("//button[contains(.,'Products')]"));

		actions.moveToElement(productsMenu).perform();
		System.out.println("Hovered over Products menu.");
		Thread.sleep(2000); // just to visually see the dropdown
	}

	// 2️⃣ Drag and drop on jQueryUI droppable
	private static void exercise2_dragAndDropJQueryUI() throws InterruptedException {
		System.out.println("\n2️⃣ Drag and drop on jQueryUI Droppable");

		driver.get("https://jqueryui.com/droppable/");

		// Demo is inside an iframe
		WebElement demoFrame = driver.findElement(By.cssSelector("iframe.demo-frame"));
		driver.switchTo().frame(demoFrame);

		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));

		actions.dragAndDrop(source, target).perform();
		System.out.println("Drag and drop performed.");

		Thread.sleep(2000);
		driver.switchTo().defaultContent();
	}

	// 3️⃣ Right click on context menu demo and select an option
	private static void exercise3_rightClickContextMenu() throws InterruptedException {
		System.out.println("\n3️⃣ Right click context menu demo and select option");

		// jQuery contextMenu demo
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

		// Element you right click on (text: 'right click me')
		WebElement rightClickArea = driver.findElement(By.cssSelector(".context-menu-one"));

		// Right click (contextClick)
		actions.contextClick(rightClickArea).perform();
		System.out.println("Performed right click.");

		// Select an option from the menu, e.g. 'Edit'
		WebElement editOption = driver
				.findElement(By.cssSelector("li.context-menu-item.context-menu-icon.context-menu-icon-edit"));
		System.out.println("Menu option text: " + editOption.getText());
		editOption.click();

		// An alert usually appears with info – handle it if present
		try {
			Alert alert = driver.switchTo().alert();
			System.out.println("Alert text after selecting option: " + alert.getText());
			alert.accept();
		} catch (NoAlertPresentException ignored) {
		}

		Thread.sleep(2000);
	}

	// 4️⃣ Double click inside demo area to change box color
	private static void exercise4_doubleClickChangeColor() throws InterruptedException {
		System.out.println("\n4️⃣ Double click demo – change box color");

		// jQuery dblclick event page (has a demo that toggles background color)
		driver.get("https://api.jquery.com/dblclick/");

		// On this page the demo area is usually the first <iframe> or direct <div>.
		// Easiest approach: find the first <iframe> and switch if it exists.
		List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
		if (!iframes.isEmpty()) {
			driver.switchTo().frame(iframes.get(0));
		}

		// In the example, the box is just a <div> element
		WebElement box = driver.findElement(By.tagName("div"));

		// Double-click on the box
		actions.doubleClick(box).perform();
		System.out.println("Double-click performed on box (color should toggle).");

		Thread.sleep(2000);
		driver.switchTo().defaultContent();
	}

	// 5️⃣ Bonus – Ctrl + A, Ctrl + C, Ctrl + V using keyDown()/keyUp()
	private static void exercise5_keyboardShortcutsCopyPaste() throws InterruptedException {
		System.out.println("\n5️⃣ Bonus 🎯 – Keyboard shortcuts Ctrl+A, Ctrl+C, Ctrl+V");

		// Use a simple login page with 2 text fields
		driver.get("https://the-internet.herokuapp.com/login");

		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));

		username.click();
		username.sendKeys("Selenium Keyboard Demo");

		// Ctrl + A (select all)
		actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();

		// Ctrl + C (copy)
		actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();

		// Move to password field
		password.click();

		// Ctrl + V (paste)
		actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

		System.out.println("Text copied from username to password using Ctrl+A / C / V.");
		Thread.sleep(2000);
	}
}
