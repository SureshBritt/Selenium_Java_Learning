package day18;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class ShadowDomPractice {

	private static WebDriver driver;
	private static JavascriptExecutor js;

	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== Shadow DOM Practice ===\n");

		ChromeOptions options = new ChromeOptions();
		// options.addArguments("--remote-allow-origins=*"); // if needed on your setup

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		js = (JavascriptExecutor) driver;

		try {
			exercise1_chromeDownloadsShadowDom();
			exercise2_getShadowRootNested();
			exercise3_getElementInsideShadowDOMHelperDemo();
			exercise4_nestedShadowChainedJs();
			exercise5_polymerShadowDomLabel();
		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Practice completed. Browser closed.");
		}
	}

	// 1️⃣ Access and print text from chrome://downloads shadow DOM using JS
	private static void exercise1_chromeDownloadsShadowDom() throws InterruptedException {
		System.out.println("1️⃣ Access chrome://downloads shadow DOM via JavaScript");

		driver.get("chrome://downloads/");
		Thread.sleep(2000);

		// Example: grab toolbar title text inside nested shadow roots
		String title = (String) js.executeScript("return document.querySelector('downloads-manager')"
				+ "  .shadowRoot.querySelector('#toolbar')" + "  .shadowRoot.querySelector('h1').innerText;");

		System.out.println("Downloads toolbar title from shadow DOM: " + title);

		// You can also access other fields inside the downloads list similarly.
		System.out.println("--------------------------------------------------\n");
	}

	// 2️⃣ Use Selenium 4 getShadowRoot() API to interact with nested elements
	private static void exercise2_getShadowRootNested() throws InterruptedException {
		System.out.println("2️⃣ Use Selenium 4 getShadowRoot() to interact with nested elements");

		// Example Polymer/shadow DOM demo site
		driver.get("https://shop.polymer-project.org/");
		Thread.sleep(3000); // allow page + web components to load

		// Host element (top-level custom element)
		WebElement shopAppHost = driver.findElement(By.tagName("shop-app"));
		SearchContext shopAppShadow = shopAppHost.getShadowRoot();

		// Inside shadow root, find header / toolbar
		WebElement header = shopAppShadow.findElement(By.cssSelector("app-header app-toolbar"));
		System.out.println("Found app-toolbar inside shop-app shadow root.");

		// Try finding a logo or title-like element inside header
		WebElement logoOrTitle = header.findElement(By.cssSelector("a[href='#']"));
		System.out.println("Header element text (logo/title): " + logoOrTitle.getText());

		System.out.println("--------------------------------------------------\n");
	}

	// 3️⃣ Helper method getElementInsideShadowDOM(host, cssSelector) demo
	private static void exercise3_getElementInsideShadowDOMHelperDemo() throws InterruptedException {
		System.out.println("3️⃣ Helper getElementInsideShadowDOM(host, cssSelector) demo");

		driver.get("https://shop.polymer-project.org/");
		Thread.sleep(3000);

		WebElement shopAppHost = driver.findElement(By.tagName("shop-app"));
		WebElement someElement = getElementInsideShadowDOM(shopAppHost, "app-header app-toolbar a[href='#']");

		System.out.println("Element inside shadow DOM via helper: " + someElement.getText());
		System.out.println("--------------------------------------------------\n");
	}

	/**
	 * 3️⃣ Helper: Returns an element inside a shadow DOM given the host and a CSS
	 * selector. Uses Selenium 4's getShadowRoot().
	 */
	public static WebElement getElementInsideShadowDOM(WebElement host, String cssSelector) {
		SearchContext shadowRoot = host.getShadowRoot();
		return shadowRoot.findElement(By.cssSelector(cssSelector));
	}

	// 4️⃣ Bonus 🎯 – Navigate through two layers of nested shadow roots using
	// chained JS
	private static void exercise4_nestedShadowChainedJs() throws InterruptedException {
		System.out.println("4️⃣ Bonus 🎯 – Two-layer nested shadow roots via chained JS");

		driver.get("https://shop.polymer-project.org/");
		Thread.sleep(3000);

		// Example of chaining shadowRoot in JS:
		// shop-app (host) -> shadowRoot -> iron-pages > shop-home (child) -> shadowRoot
		// -> some element
		String homeTitle = (String) js.executeScript("const app = document.querySelector('shop-app');"
				+ "const appRoot = app.shadowRoot;" + "const home = appRoot.querySelector('iron-pages > shop-home');"
				+ "if (!home) return 'shop-home not found';" + "const homeRoot = home.shadowRoot;"
				+ "const titleEl = homeRoot.querySelector('h2, .title, .hero-text');"
				+ "return titleEl ? titleEl.innerText : 'Title element not found';");

		System.out.println("Text from nested shadow DOM via chained JS: " + homeTitle);
		System.out.println("--------------------------------------------------\n");
	}

	// 5️⃣ Pro – Access a shadow DOM element from a Polymer-based site and extract
	// visible label
	private static void exercise5_polymerShadowDomLabel() throws InterruptedException {
		System.out.println("5️⃣ Pro – Access Polymer site shadow DOM and extract visible label");

		driver.get("https://shop.polymer-project.org/");
		Thread.sleep(3000);

		// Top-level custom element
		WebElement shopAppHost = driver.findElement(By.tagName("shop-app"));
		SearchContext shopRoot = shopAppHost.getShadowRoot();

		// Extract some visible label/text from header or nav
		// (Selectors may need adjustment if DOM changes)
		WebElement header = shopRoot.findElement(By.cssSelector("app-header app-toolbar"));
		WebElement labelCandidate;

		try {
			labelCandidate = header.findElement(By.cssSelector(".logo, .title, a[href='#']"));
		} catch (NoSuchElementException e) {
			labelCandidate = header; // fallback to header text
		}

		System.out.println("Extracted label text from Polymer shadow DOM: " + labelCandidate.getText());
		System.out.println("--------------------------------------------------\n");
	}
}
