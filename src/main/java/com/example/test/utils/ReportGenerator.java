package com.example.test.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReportGenerator {
    private List<TestResult> testResults;
    private String reportPath;

    public ReportGenerator() {
        this.testResults = new ArrayList<>();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        this.reportPath = "target/test-reports/test-report-" + timestamp + ".json";
    }

    public void addTestResult(String testName, boolean passed, String message) {
        TestResult result = new TestResult();
        result.setTestName(testName);
        result.setPassed(passed);
        result.setMessage(message);
        result.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        testResults.add(result);
    }

    public void generateReport() {
        try {
            // 创建报告目录
            File reportDir = new File("target/test-reports");
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }

            // 计算测试统计信息
            int totalTests = testResults.size();
            int passedTests = (int) testResults.stream().filter(TestResult::isPassed).count();
            double passRate = totalTests > 0 ? (double) passedTests / totalTests * 100 : 0;

            // 创建报告对象
            TestReport report = new TestReport();
            report.setTotalTests(totalTests);
            report.setPassedTests(passedTests);
            report.setPassRate(passRate);
            report.setTestResults(testResults);
            report.setGeneratedAt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            // 写入JSON文件
            ObjectMapper mapper = new ObjectMapper();
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(reportPath), report);

            // 生成HTML报告
            generateHtmlReport(report);

            System.out.println("Test report generated at: " + reportPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void generateHtmlReport(TestReport report) throws IOException {
        String htmlPath = reportPath.replace(".json", ".html");
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>");
        html.append("<html lang=\"en\">");
        html.append("<head>");
        html.append("<meta charset=\"UTF-8\">");
        html.append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        html.append("<title>Test Report</title>");
        html.append("<style>");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
        html.append(".header { background-color: #f2f2f2; padding: 20px; border-radius: 5px; }");
        html.append(".summary { margin: 20px 0; }");
        html.append(".summary-item { display: inline-block; margin-right: 30px; }");
        html.append(".test-results { margin-top: 30px; }");
        html.append("table { width: 100%; border-collapse: collapse; }");
        html.append("th, td { padding: 10px; text-align: left; border-bottom: 1px solid #ddd; }");
        html.append("th { background-color: #f2f2f2; }");
        html.append(".passed { color: green; }");
        html.append(".failed { color: red; }");
        html.append("</style>");
        html.append("</head>");
        html.append("<body>");
        html.append("<div class=\"header\">");
        html.append("<h1>Automated Test Report</h1>");
        html.append("<p>Generated at: " + report.getGeneratedAt() + "</p>");
        html.append("</div>");
        html.append("<div class=\"summary\">");
        html.append("<div class=\"summary-item\"><strong>Total Tests:</strong> " + report.getTotalTests() + "</div>");
        html.append("<div class=\"summary-item\"><strong>Passed Tests:</strong> " + report.getPassedTests() + "</div>");
        html.append("<div class=\"summary-item\"><strong>Pass Rate:</strong> " + String.format("%.2f", report.getPassRate()) + "%</div>");
        html.append("</div>");
        html.append("<div class=\"test-results\">");
        html.append("<h2>Test Results</h2>");
        html.append("<table>");
        html.append("<tr><th>Test Name</th><th>Status</th><th>Message</th><th>Timestamp</th></tr>");

        for (TestResult result : report.getTestResults()) {
            html.append("<tr>");
            html.append("<td>" + result.getTestName() + "</td>");
            html.append("<td class=\"" + (result.isPassed() ? "passed" : "failed") + "\">" + (result.isPassed() ? "PASSED" : "FAILED") + "</td>");
            html.append("<td>" + result.getMessage() + "</td>");
            html.append("<td>" + result.getTimestamp() + "</td>");
            html.append("</tr>");
        }

        html.append("</table>");
        html.append("</div>");
        html.append("</body>");
        html.append("</html>");

        FileUtils.writeStringToFile(new File(htmlPath), html.toString(), "UTF-8");
        System.out.println("HTML report generated at: " + htmlPath);
    }

    public String getReportPath() {
        return reportPath;
    }

    // 内部类
    public static class TestReport {
        private int totalTests;
        private int passedTests;
        private double passRate;
        private List<TestResult> testResults;
        private String generatedAt;

        public int getTotalTests() { return totalTests; }
        public void setTotalTests(int totalTests) { this.totalTests = totalTests; }
        public int getPassedTests() { return passedTests; }
        public void setPassedTests(int passedTests) { this.passedTests = passedTests; }
        public double getPassRate() { return passRate; }
        public void setPassRate(double passRate) { this.passRate = passRate; }
        public List<TestResult> getTestResults() { return testResults; }
        public void setTestResults(List<TestResult> testResults) { this.testResults = testResults; }
        public String getGeneratedAt() { return generatedAt; }
        public void setGeneratedAt(String generatedAt) { this.generatedAt = generatedAt; }
    }

    public static class TestResult {
        private String testName;
        private boolean passed;
        private String message;
        private String timestamp;

        public String getTestName() { return testName; }
        public void setTestName(String testName) { this.testName = testName; }
        public boolean isPassed() { return passed; }
        public void setPassed(boolean passed) { this.passed = passed; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    }
}
