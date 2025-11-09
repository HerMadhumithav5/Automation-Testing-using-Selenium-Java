package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OpenCartProductSearchTest {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            System.out.println("✅ Step 1: Opening OpenCart demo site...");
            driver.get("https://demo.opencartworks.com/opencart/ocdemo/");
            driver.manage().window().maximize();
            Thread.sleep(3000);

            System.out.println("✅ Step 2: Searching for a product (Laptop)...");
            WebElement searchBox = driver.findElement(By.name("search"));
            searchBox.sendKeys("Laptop");
            driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg")).click();
            Thread.sleep(3000);

            System.out.println("✅ Step 3: Clicking the first product...");
            WebElement firstProduct = driver.findElement(By.cssSelector(".product-thumb h4 a"));
            firstProduct.click();
            Thread.sleep(2000);

            System.out.println("✅ Step 4: Adding to cart...");
            WebElement addToCartBtn = driver.findElement(By.id("button-cart"));
            addToCartBtn.click();
            Thread.sleep(2000);

            System.out.println("✅ Step 5: Verifying success message...");
            WebElement successAlert = driver.findElement(By.cssSelector(".alert-success"));
            if (successAlert.isDisplayed()) {
                System.out.println("🎉 Test Passed: Product added to cart successfully!");
            } else {
                System.out.println("❌ Test Failed: Success message not displayed.");
            }

        } catch (Exception e) {
            System.out.println("❌ Test failed due to: " + e.getMessage());
        } finally {
            System.out.println("✅ Step 6: Closing browser...");
            driver.quit();
        }
    }
}
