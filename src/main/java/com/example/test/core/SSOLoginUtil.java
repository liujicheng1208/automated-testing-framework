package com.example.test.core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SSOLoginUtil {
    private WebDriver driver;
    private WebDriverWait wait;

    public SSOLoginUtil(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void login(String ssoUrl, String username, String password) {
        driver.get(ssoUrl);
        
        // 等待用户名输入框出现并输入
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys(username);
        
        // 等待密码输入框出现并输入
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys(password);
        
        // 等待登录按钮出现并点击
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();
        
        // 等待登录完成，跳转回应用
        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    public boolean isLoggedIn() {
        // 检查是否存在登录成功后的元素
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-profile")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        // 点击登出按钮
        wait.until(ExpectedConditions.elementToBeClickable(By.id("logout-button"))).click();
        
        // 等待登出完成
        wait.until(ExpectedConditions.urlContains("login"));
    }
}
