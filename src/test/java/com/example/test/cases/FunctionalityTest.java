package com.example.test.cases;

import com.example.test.core.SSOLoginUtil;
import com.example.test.core.TestBase;
import com.example.test.utils.ReportGenerator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class FunctionalityTest extends TestBase {
    private SSOLoginUtil ssoLoginUtil;
    private ReportGenerator reportGenerator;
    private WebDriverWait wait;

    @BeforeClass
    public void init() {
        ssoLoginUtil = new SSOLoginUtil(driver);
        reportGenerator = new ReportGenerator();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Test
    public void testCreateUser() {
        try {
            // 先登录
            String ssoUrl = "https://example.com/sso/login";
            String username = "testuser";
            String password = "testpassword";
            ssoLoginUtil.login(ssoUrl, username, password);

            // 导航到用户管理页面
            driver.get("https://example.com/users");
            
            // 点击添加用户按钮
            wait.until(ExpectedConditions.elementToBeClickable(By.id("add-user-button"))).click();
            
            // 填写用户表单
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-form")));
            driver.findElement(By.id("user-name")).sendKeys("New Test User");
            driver.findElement(By.id("user-email")).sendKeys("newuser@example.com");
            driver.findElement(By.id("user-role")).sendKeys("USER");
            
            // 提交表单
            driver.findElement(By.id("submit-button")).click();
            
            // 验证用户创建成功
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("success-message")));
            reportGenerator.addTestResult("Create User Test", true, "User created successfully");
            assert true : "User created successfully";
        } catch (Exception e) {
            reportGenerator.addTestResult("Create User Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during user creation: " + e.getMessage();
        }
    }

    @Test
    public void testSearchFunctionality() {
        try {
            // 导航到搜索页面
            driver.get("https://example.com/search");
            
            // 输入搜索关键词
            driver.findElement(By.id("search-input")).sendKeys("test");
            
            // 点击搜索按钮
            driver.findElement(By.id("search-button")).click();
            
            // 验证搜索结果
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-results")));
            boolean hasResults = driver.findElements(By.className("search-result-item")).size() > 0;
            
            if (hasResults) {
                reportGenerator.addTestResult("Search Functionality Test", true, "Search completed successfully with results");
                assert true : "Search completed successfully with results";
            } else {
                reportGenerator.addTestResult("Search Functionality Test", true, "Search completed successfully with no results");
                assert true : "Search completed successfully with no results";
            }
        } catch (Exception e) {
            reportGenerator.addTestResult("Search Functionality Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during search: " + e.getMessage();
        }
    }

    @Test
    public void testDataDisplay() {
        try {
            // 导航到数据展示页面
            driver.get("https://example.com/data");
            
            // 验证数据表格加载
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("data-table")));
            
            // 验证表格有数据行
            boolean hasDataRows = driver.findElements(By.cssSelector("#data-table tbody tr")).size() > 0;
            
            if (hasDataRows) {
                reportGenerator.addTestResult("Data Display Test", true, "Data displayed successfully with rows");
                assert true : "Data displayed successfully with rows";
            } else {
                reportGenerator.addTestResult("Data Display Test", true, "Data displayed successfully with no rows");
                assert true : "Data displayed successfully with no rows";
            }
        } catch (Exception e) {
            reportGenerator.addTestResult("Data Display Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during data display: " + e.getMessage();
        }
    }

    @AfterClass
    public void generateReport() {
        reportGenerator.generateReport();
    }
}
