package com.food.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingEndToEndTest extends BaseTest {

    @Test
    public void completeFoodOrder() {

        // Add Pizza
        driver.findElement(By.id("pizza")).click();

        // Add Burger
        driver.findElement(By.id("burger")).click();

        // Verify Total
        String total = driver.findElement(By.id("total")).getText();

        Assert.assertEquals(total, "Total: 300");

        // Enter Customer Details
        driver.findElement(By.id("name")).sendKeys("Aaditya");
        driver.findElement(By.id("email")).sendKeys("aaditya@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9876543210");

        // Submit Order
        driver.findElement(By.id("submit")).click();

        // Verify Success Message
        String message = driver.findElement(By.id("message")).getText();

        Assert.assertEquals(message, "Details submitted successfully");

        System.out.println("Food Order Completed Successfully!");
    }
}