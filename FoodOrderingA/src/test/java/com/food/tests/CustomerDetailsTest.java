package com.food.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerDetailsTest extends BaseTest {

    @Test
    public void enterCustomerDetails() {

        driver.findElement(By.id("name"))
              .sendKeys("Aaditya");

        driver.findElement(By.id("email"))
              .sendKeys("aaditya@gmail.com");

        driver.findElement(By.id("phone"))
              .sendKeys("9876543210");

        String name = driver.findElement(
            By.id("name")
        ).getAttribute("value");

        Assert.assertEquals(name, "Aaditya");

        System.out.println("Customer details verified");
    }
}