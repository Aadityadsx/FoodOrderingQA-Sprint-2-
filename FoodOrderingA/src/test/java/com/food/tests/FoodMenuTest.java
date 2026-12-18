package com.food.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FoodMenuTest extends BaseTest {

    @Test(priority = 1)
    public void verifyPizza() {


        boolean pizza = driver.findElement(
            By.id("pizza")
        ).isDisplayed();

        Assert.assertTrue(pizza);

        System.out.println("Pizza verified");
    }
    @Test(priority = 2)
    public void verifyBurger() {

        boolean burger = driver.findElement(
            By.id("burger")
        ).isDisplayed();

        Assert.assertTrue(burger);

        System.out.println("Burger verified");
    }

    @Test(priority = 3)
    public void verifySandwich() {

        boolean sandwich = driver.findElement(
            By.id("sandwich")
        ).isDisplayed();

        Assert.assertTrue(sandwich);

        System.out.println("Sandwich verified");
    }
}