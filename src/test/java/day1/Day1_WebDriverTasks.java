package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Day1_WebDriverTasks {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Selenium Practice Tasks ===\n");

        // Setup WebDriverManager for Chrome
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        //Setup WebDriverManager for firefox
      //  WebDriverManager.firefoxdriver().setup(); 
       // WebDriver driver = new FirefoxDriver();
        
      //Setup WebDriverManager for Edge
//        WebDriverManager.edgedriver().setup();
//          WebDriver driver = new EdgeDriver();

        // --- Exercise 1: Print titles of 3 websites ---
        System.out.println("1️⃣ Exercise 1 – Print titles of 3 different websites");

        String[] sites = {"https://www.google.com", "https://www.amazon.com", "https://www.linkedin.com"};
        for (String site : sites) {
            driver.get(site);
            System.out.println("Title of " + site + " → " + driver.getTitle());
        }

        // --- Exercise 2: Print current URL ---
        System.out.println("\n2️⃣ Exercise 2 – Print current URL");
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // --- Exercise 3: Open a page, wait 3 sec, then close it ---
        System.out.println("\n3️⃣ Exercise 3 – Open, wait, and close");
        driver.get("https://www.selenium.dev");
        Thread.sleep(3000); // wait 3 seconds
        driver.close(); // closes the current tab

        // --- Exercise 4 (Bonus): Run on different browsers ---
        System.out.println("\n4️⃣ Exercise 4 (Bonus) – Try Firefox or Edge");
        System.out.println("👉 Replace Chrome setup with:");
        System.out.println("   WebDriverManager.firefoxdriver().setup(); WebDriver driver = new FirefoxDriver();");
        System.out.println("   or");
        System.out.println("   WebDriverManager.edgedriver().setup(); WebDriver driver = new EdgeDriver();");
    }
}
