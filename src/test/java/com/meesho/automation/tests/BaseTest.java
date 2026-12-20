package com.meesho.automation.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.meesho.automation.config.ConfigReader;
import com.meesho.automation.factory.DriverFactory;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        String browser = ConfigReader.getBrowser();

        boolean headless = Boolean.parseBoolean(
                ConfigReader.getProperty("headless")
        );

        // Initialize browser
        DriverFactory.initDriver(browser, headless);

        driver = DriverFactory.getDriver();

        // Browser timeouts
        driver.manage().timeouts()
                .implicitlyWait(Duration.ZERO);

        driver.manage().timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(
                                Integer.parseInt(
                                        ConfigReader.getProperty(
                                                "pageLoadTimeout"
                                        )
                                )
                        )
                );

        // Open Meesho
        driver.get(ConfigReader.getBaseUrl());

        System.out.println("Browser launched successfully");
        System.out.println("Application URL: "
                + driver.getCurrentUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        DriverFactory.quitDriver();

        System.out.println("Browser closed successfully");
    }
}
