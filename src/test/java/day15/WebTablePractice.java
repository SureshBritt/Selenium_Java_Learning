package day15;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class WebTablePractice {

	private static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		System.out.println("=== Web Table Practice ===\n");

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		try {
			exercise1_printBookTable();
			exercise2_findBookByAuthorMukesh();
			exercise3_dataTablesPagination();
			exercise4_getCellValueDemo();
			exercise5_collectTableInto2DList();
		} finally {
			Thread.sleep(2000);
			driver.quit();
			System.out.println("\n✅ Practice completed. Browser closed.");
		}
	}

	// 1️⃣ Print all rows and columns from BookTable
	private static void exercise1_printBookTable() {
		System.out.println("1️⃣ Print all rows and columns from BookTable");

		driver.get("https://testautomationpractice.blogspot.com/");

		// BookTable on that page usually has name='BookTable'
		WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));

		List<WebElement> rows = table.findElements(By.tagName("tr"));
		System.out.println("Total rows (including header): " + rows.size());
		System.out.println("BookTable data:");

		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("th"));
			if (cells.isEmpty()) { // if not header row, use <td>
				cells = row.findElements(By.tagName("td"));
			}
			for (WebElement cell : cells) {
				System.out.print(cell.getText() + " | ");
			}
			System.out.println();
		}
		System.out.println("--------------------------------------------------\n");
	}

	// 2️⃣ Find and print book name where author = "Mukesh"
	private static void exercise2_findBookByAuthorMukesh() {
		System.out.println("2️⃣ Find and print book name where author = 'Mukesh'");

		WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));

		// Table columns: BookName | Author | Subject | Price
		for (int i = 1; i < rows.size(); i++) { // start from 1 to skip header
			List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
			String author = cells.get(1).getText().trim();
			String bookName = cells.get(0).getText().trim();
			if ("Mukesh".equalsIgnoreCase(author)) {
				System.out.println("Author Mukesh wrote: " + bookName);
			}
		}
		System.out.println("--------------------------------------------------\n");
	}

	// 3️⃣ Handle pagination in DataTables → print all employee names
	private static void exercise3_dataTablesPagination() throws InterruptedException {
		System.out.println("3️⃣ Handle pagination in DataTables → print all employee names");

		// Navigate to a DataTables example embedded on the same page
		driver.get("https://testautomationpractice.blogspot.com/");

		// Scroll down a bit so table area is in view (optional)
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 1000);");
		Thread.sleep(1000);

		// This part assumes there's a DataTable with id 'example' (common DataTables
		// demo ID).
		// Inspect the page and update IDs/XPaths if needed.
		try {
			WebElement table = driver.findElement(By.id("productTable"));
			List<String> allEmployeeNames = new ArrayList<>();

			while (true) {
				List<WebElement> rows = table.findElements(By.cssSelector("tbody tr"));

				for (WebElement row : rows) {
					List<WebElement> cells = row.findElements(By.tagName("td"));
					if (!cells.isEmpty()) {
						String empName = cells.get(0).getText(); // assuming Name is first column
						allEmployeeNames.add(empName);
					}
				}

				// Locate Next button for DataTables
				WebElement nextBtn = driver.findElement(By.id("example_next"));
				String clazz = nextBtn.getAttribute("class");

				// If "disabled" in class, end
				if (clazz.contains("disabled")) {
					break;
				} else {
					nextBtn.click();
					Thread.sleep(1000); // wait for next page to load
					table = driver.findElement(By.id("example")); // re-locate after page update
				}
			}

			System.out.println("All employee names from DataTables:");
			for (String name : allEmployeeNames) {
				System.out.println(" - " + name);
			}

		} catch (NoSuchElementException e) {
			System.out.println("⚠️ DataTables example not found with id='example'.");
			System.out.println("   Inspect the table and adjust IDs/XPaths accordingly.");
		}

		System.out.println("--------------------------------------------------\n");
	}

	// 4️⃣ Bonus – getCellValue(row, column) dynamic method
	private static void exercise4_getCellValueDemo() {
		System.out.println("4️⃣ Bonus 🎯 – getCellValue(row, column) demo");

		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));

		// Example: get value at row 2, col 3 (1-based indices, including header row)
		String cellValue = getCellValue(table, 2, 3);
		System.out.println("Cell (row 2, col 3) = " + cellValue);

		System.out.println("--------------------------------------------------\n");
	}

	/**
	 * Generic helper to return cell text for a given table, row, and column.
	 * rowIndex, colIndex are 1-based (including header row).
	 */
	public static String getCellValue(WebElement table, int rowIndex, int colIndex) {
		WebElement row = table.findElement(By.xpath(".//tr[" + rowIndex + "]"));
		// try th then td
		List<WebElement> cells = row.findElements(By.tagName("th"));
		if (cells.isEmpty()) {
			cells = row.findElements(By.tagName("td"));
		}
		if (colIndex <= 0 || colIndex > cells.size()) {
			throw new IllegalArgumentException("Invalid column index: " + colIndex);
		}
		return cells.get(colIndex - 1).getText();
	}

	// 5️⃣ Pro – Collect all table data into 2D List and print formatted report
	private static void exercise5_collectTableInto2DList() {
		System.out.println("5️⃣ Pro – Collect BookTable data into 2D List and print report");

		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));

		List<List<String>> tableData = new ArrayList<>();

		List<WebElement> rows = table.findElements(By.tagName("tr"));
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("th"));
			if (cells.isEmpty()) {
				cells = row.findElements(By.tagName("td"));
			}
			List<String> rowData = new ArrayList<>();
			for (WebElement cell : cells) {
				rowData.add(cell.getText());
			}
			tableData.add(rowData);
		}

		// Pretty print the 2D list as a table-like report
		System.out.println("Formatted BookTable Report:");
		for (List<String> row : tableData) {
			for (String col : row) {
				System.out.printf("%-20s", col); // pad columns
			}
			System.out.println();
		}

		System.out.println("--------------------------------------------------\n");
	}
}
