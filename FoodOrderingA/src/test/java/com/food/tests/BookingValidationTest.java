package com.food.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingValidationTest extends BaseTest {

    @Test
    public void verifyEmptyNameValidation() {

        driver.findElement(By.id("submit")).click();

        String message = driver.findElement(
            By.id("message")
        ).getText();

        Assert.assertEquals(message, "Please enter your name");

        System.out.println("Validation test passed");
    }
}