package com.modules;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import com.base.BaseTest;
import java.time.Duration;

public class ProductTest extends BaseTest {

    @Test
    public void productTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("standard_user");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys("secret_sauce");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();

        // Click product
        WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sauce Labs Backpack")));
        productLink.click();

        // Verify product detail page
        WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_details_name")));
        Assert.assertEquals(productTitle.getText(), "Sauce Labs Backpack");
    }
    
    @AfterClass
    public void afterClass() {
    	System.out.println("\n================================");
        System.out.println("ProductTest completed successfully!");
    	System.out.println("\n================================");
    }

}