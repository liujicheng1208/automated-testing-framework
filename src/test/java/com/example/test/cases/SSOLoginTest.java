package com.example.test.cases;

import com.example.test.core.SSOLoginUtil;
import com.example.test.core.TestBase;
import com.example.test.utils.ReportGenerator;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SSOLoginTest extends TestBase {
    private SSOLoginUtil ssoLoginUtil;
    private ReportGenerator reportGenerator;

    @BeforeClass
    public void init() {
        ssoLoginUtil = new SSOLoginUtil(driver);
        reportGenerator = new ReportGenerator();
    }

    @Test
    public void testSSOLogin() {
        try {
            // 这里使用示例 SSO URL，实际使用时需要替换为真实的 SSO 登录地址
            String ssoUrl = "https://example.com/sso/login";
            String username = "testuser";
            String password = "testpassword";

            ssoLoginUtil.login(ssoUrl, username, password);
            boolean isLoggedIn = ssoLoginUtil.isLoggedIn();

            if (isLoggedIn) {
                reportGenerator.addTestResult("SSO Login Test", true, "SSO login successful");
                assert true : "SSO login successful";
            } else {
                reportGenerator.addTestResult("SSO Login Test", false, "SSO login failed");
                assert false : "SSO login failed";
            }
        } catch (Exception e) {
            reportGenerator.addTestResult("SSO Login Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during SSO login: " + e.getMessage();
        }
    }

    @Test
    public void testSSOLogout() {
        try {
            ssoLoginUtil.logout();
            reportGenerator.addTestResult("SSO Logout Test", true, "SSO logout successful");
            assert true : "SSO logout successful";
        } catch (Exception e) {
            reportGenerator.addTestResult("SSO Logout Test", false, "Exception: " + e.getMessage());
            assert false : "Exception during SSO logout: " + e.getMessage();
        }
    }

    @AfterClass
    public void generateReport() {
        reportGenerator.generateReport();
    }
}
