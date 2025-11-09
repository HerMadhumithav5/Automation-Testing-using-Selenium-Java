package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventoryWebixTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://webix.com/demos/inventory-app/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            // Wait for main layout to appear
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.webix_view")));
            Thread.sleep(7000); // give extra time for full render

            // Click Add
            WebElement addButton = driver.findElement(By.xpath("//div[text()='Add']"));
            addButton.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Name']")));

            WebElement nameField = driver.findElement(By.xpath("//input[@placeholder='Name']"));
            nameField.sendKeys("Selenium Test Product");

            WebElement priceField = driver.findElement(By.xpath("//input[@placeholder='Price']"));
            priceField.sendKeys("250");

            WebElement quantityField = driver.findElement(By.xpath("//input[@placeholder='Count']"));
            quantityField.sendKeys("10");

            WebElement saveButton = driver.findElement(By.xpath("//div[text()='Save']"));
            saveButton.click();

            System.out.println("✅ Product added successfully!");
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
