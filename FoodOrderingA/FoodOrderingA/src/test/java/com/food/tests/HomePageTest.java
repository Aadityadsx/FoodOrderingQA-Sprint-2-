package com.food.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
	@Test
	public void verifyWrongTitle() {

	    String title = driver.getTitle();

	    Assert.assertEquals(title, "Google");

	    System.out.println("Wrong title test");
	}

    @Test
    public void verifyTitle() {

        String title = driver.getTitle();

        Assert.assertEquals(title, "Food Ordering System");

        System.out.println("Website Title: " + title);
    }

    @Test
    public void verifyURL() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("food.html"));

        System.out.println("Website URL: " + url);
    }
}