package com.example.test.core;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class TestBase {
    protected WebDriver driver;

    @BeforeClass
    @Parameters({"browser"})
    public void setUp(String browser) {
        driver = WebDriverManager.getDriver(browser);
    }

    @AfterClass
    public void tearDown() {
        WebDriverManager.quitDriver();
    }

    public WebDriver getDriver() {
        return driver;
    }
}
