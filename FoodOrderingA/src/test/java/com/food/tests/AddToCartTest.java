package com.food.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addFoodToCart() {

        // Add Pizza
        driver.findElement(By.id("pizza")).click();

        String cart = driver.findElement(
            By.id("cartCount")
        ).getText();

        Assert.assertEquals(cart, "Cart Items: 1");

        System.out.println("Pizza added successfully");
    }

    @Test
    public void verifyTotalPrice() {

        // Add Pizza
        driver.findElement(By.id("pizza")).click();

        // Add Burger
        driver.findElement(By.id("burger")).click();

        String total = driver.findElement(
            By.id("total")
        ).getText();

        Assert.assertEquals(total, "Total: 300");

        System.out.println("Total price verified");
    }
}