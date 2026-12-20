package com.meesho.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserLaunchTest extends BaseTest {

    @Test
    public void verifyMeeshoApplicationLaunch() {

        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                actualUrl.contains("meesho.com"),
                "Meesho application failed to launch"
        );

        System.out.println(
                "Meesho application launched successfully"
        );
    }
}
