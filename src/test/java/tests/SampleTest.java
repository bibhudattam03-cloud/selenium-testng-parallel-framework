package tests;

import base.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest {
    @Test
    public void testGoogleTitle(){
        DriverManager.getDriver().get("https://www.google.com");
        System.out.println("Running on Thread: " + Thread.currentThread().getId());
        String title = DriverManager.getDriver().getTitle();
        Assert.assertEquals(title, "Google");
    }
}