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

public class PageLoadTest extends TestBase {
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
    public void testHomePageLoad() {
        try {
            // 先登录
            String ssoUrl = "https://example.com/sso/login";
            String username = "testuser";
            String password = "testpassword";
            ssoLoginUtil.login(ssoUrl, username, password);

            // 导航到首页
            driver.get("https://example.com/home");
            
            // 验证首页加载成功
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("home-page-content")));
            reportGenerator.addTestResult("Home Page Load Test", true, "Home page loaded successfully");
            assert true : "Home page loaded successfully";
        } catch (Exception e) {
            reportGenerator.addTestResult("Home Page Load Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during home page load: " + e.getMessage();
        }
    }

    @Test
    public void testDashboardPageLoad() {
        try {
            // 导航到仪表盘页面
            driver.get("https://example.com/dashboard");
            
            // 验证仪表盘页面加载成功
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dashboard-content")));
            reportGenerator.addTestResult("Dashboard Page Load Test", true, "Dashboard page loaded successfully");
            assert true : "Dashboard page loaded successfully";
        } catch (Exception e) {
            reportGenerator.addTestResult("Dashboard Page Load Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during dashboard page load: " + e.getMessage();
        }
    }

    @Test
    public void testUserManagementPageLoad() {
        try {
            // 导航到用户管理页面
            driver.get("https://example.com/users");
            
            // 验证用户管理页面加载成功
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-management-content")));
            reportGenerator.addTestResult("User Management Page Load Test", true, "User management page loaded successfully");
            assert true : "User management page loaded successfully";
        } catch (Exception e) {
            reportGenerator.addTestResult("User Management Page Load Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during user management page load: " + e.getMessage();
        }
    }

    @AfterClass
    public void generateReport() {
        reportGenerator.generateReport();
    }
}
