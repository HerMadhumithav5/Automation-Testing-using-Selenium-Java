package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class AmazonAddToCart {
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
            searchBox.sendKeys("dress");
            driver.findElement(By.id("nav-search-submit-button")).click();
            System.out.println("Test Case 2: Product search executed successfully ✅");

            // Step 3: Wait for results and click the first product
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.s-main-slot")));

            WebElement firstProduct = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[@data-component-type='s-search-result']//img)[1]"))
            );
            firstProduct.click();
            System.out.println("Test Case 3: Product opened successfully ✅");

            // Step 4: Wait and click 'Add to Cart' (if present)
            WebElement addToCartButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button"))
            );
            addToCartButton.click();
            System.out.println("Test Case 4: Product added to cart successfully ✅");

        } catch (Exception e) {
            System.out.println("❌ Test failed due to: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Browser closed. Test execution completed ✅");
        }
    }
}
