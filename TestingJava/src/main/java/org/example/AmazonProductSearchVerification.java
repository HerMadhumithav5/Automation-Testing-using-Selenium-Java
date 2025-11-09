package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class AmazonProductSearchVerification {
    public static void main(String[] args) {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            // Step 1: Open Amazon
            driver.manage().window().maximize();
            driver.get("https://www.amazon.in/");
            System.out.println("Test Case 1: Amazon homepage opened successfully ✅");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Step 2: Search for 'dress'
            WebElement searchBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))
            );
            String searchKeyword = "dress";
            searchBox.sendKeys(searchKeyword);
            driver.findElement(By.id("nav-search-submit-button")).click();
            System.out.println("Test Case 2: Product search executed successfully ✅");

            // Step 3: Wait for search results to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.s-main-slot")));

            // Step 4: Collect product titles
            List<WebElement> productTitles = driver.findElements(By.cssSelector("span.a-size-medium.a-color-base.a-text-normal"));

            // Step 5: Verify each product title for keyword match
            int checkedCount = 0;
            int relevantCount = 0;

            for (WebElement title : productTitles) {
                String productName = title.getText().toLowerCase();
                checkedCount++;
                if (productName.contains(searchKeyword.toLowerCase())) {
                    relevantCount++;
                }
                // Print first few for verification
                if (checkedCount <= 5) {
                    System.out.println("Product " + checkedCount + ": " + productName);
                }
            }

            // Step 6: Validate result relevance
            if (relevantCount >= (checkedCount * 0.7)) { // 70% relevance threshold
                System.out.println("✅ Test Case 3: Search results are relevant to the keyword '" + searchKeyword + "'");
            } else {
                System.out.println("❌ Defect Found: Search results contain irrelevant items for keyword '" + searchKeyword + "'");
            }

        } catch (Exception e) {
            System.out.println("❌ Test failed due to: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Browser closed. Test execution completed ✅");
        }
    }
}
