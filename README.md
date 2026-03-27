# Automated Testing Framework

## 项目概述

这是一个企业级自动化测试框架，专为部署在 Kubernetes (K8S) 上的系统设计。该框架使用 Selenium 进行 UI 自动化测试，支持 SSO (Single Sign-On) 用户认证，并提供详细的测试报告生成功能。

### 核心功能

- **SSO 登录测试**：模拟用户通过 SSO 登录系统
- **核心页面加载验证**：验证系统核心页面是否正常加载
- **关键功能操作流程验证**：测试系统的核心功能，如表单提交、数据显示等
- **测试报告生成**：生成详细的测试报告，包括测试通过率、失败详情等

## 技术栈

- **后端**：Java
- **测试框架**：TestNG
- **UI 自动化**：Selenium WebDriver
- **依赖管理**：Maven
- **报告生成**：自定义报告生成器（支持 JSON 和 HTML 格式）

## 项目结构

```
automated-testing-framework/
├── src/
│   ├── main/java/com/example/test/
│   │   ├── core/           # 核心框架类
│   │   │   ├── WebDriverManager.java  # WebDriver 管理
│   │   │   ├── TestBase.java          # 测试基类
│   │   │   └── SSOLoginUtil.java      # SSO 登录工具
│   │   └── utils/          # 工具类
│   │       └── ReportGenerator.java   # 报告生成器
│   └── test/java/com/example/test/
│       └── cases/          # 测试用例
│           ├── SSOLoginTest.java      # SSO 登录测试
│           ├── PageLoadTest.java      # 页面加载测试
│           └── FunctionalityTest.java # 功能测试
├── pom.xml                 # Maven 配置文件
├── testng.xml              # TestNG 配置文件
└── README.md               # 项目说明文档
```

## 如何运行测试框架

### 前提条件

- Java 11 或更高版本
- Maven 3.6 或更高版本
- Chrome 或 Firefox 浏览器
- 相应的 WebDriver（ChromeDriver 或 GeckoDriver）

### 配置步骤

1. **克隆仓库**

```bash
git clone <repository-url>
cd automated-testing-framework
```

2. **配置 WebDriver**

确保 ChromeDriver 或 GeckoDriver 已添加到系统 PATH 中，或者在代码中指定其路径。

3. **修改测试配置**

在测试用例中修改以下配置：
- SSO 登录 URL
- 用户名和密码
- 测试目标系统的 URL

4. **运行测试**

使用 Maven 运行测试：

```bash
mvn test
```

### 查看测试报告

测试完成后，报告将生成在 `target/test-reports/` 目录中，包含：
- JSON 格式的详细报告
- HTML 格式的可视化报告

## 如何在 Kubernetes 环境中部署和运行测试框架

### 前提条件

- Kubernetes 集群
- kubectl 命令行工具
- Docker

### 部署步骤

1. **构建 Docker 镜像**

创建 Dockerfile：

```dockerfile
FROM openjdk:11

WORKDIR /app

COPY pom.xml .
COPY src/ src/

RUN apt-get update && apt-get install -y wget unzip curl
RUN wget -q https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb
RUN dpkg -i google-chrome-stable_current_amd64.deb || apt-get -fy install
RUN wget -q https://chromedriver.storage.googleapis.com/114.0.5735.90/chromedriver_linux64.zip
RUN unzip chromedriver_linux64.zip
RUN mv chromedriver /usr/local/bin/
RUN chmod +x /usr/local/bin/chromedriver

RUN mvn dependency:go-offline

CMD ["mvn", "test"]
```

构建镜像：

```bash
docker build -t automated-testing-framework .
```

2. **推送镜像到容器仓库**

```bash
docker tag automated-testing-framework <registry>/automated-testing-framework:latest
docker push <registry>/automated-testing-framework:latest
```

3. **创建 Kubernetes 配置文件**

创建 `testing-job.yaml`：

```yaml
apiVersion: batch/v1
kind: Job
metadata:
  name: automated-testing
spec:
  template:
    spec:
      containers:
      - name: testing-framework
        image: <registry>/automated-testing-framework:latest
        env:
        - name: SSO_URL
          value: "https://example.com/sso/login"
        - name: USERNAME
          value: "testuser"
        - name: PASSWORD
          value: "testpassword"
      restartPolicy: Never
  backoffLimit: 4
```

4. **提交到 Kubernetes**

```bash
kubectl apply -f testing-job.yaml
```

5. **查看测试结果**

```bash
kubectl logs job/automated-testing
```

测试报告将在容器的 `target/test-reports/` 目录中生成。可以使用 `kubectl cp` 命令将报告复制到本地：

```bash
kubectl cp automated-testing-<pod-id>:/app/target/test-reports/ ./test-reports/
```

## 测试用例说明

### 1. SSOLoginTest

- **testSSOLogin**：测试 SSO 登录功能
- **testSSOLogout**：测试 SSO 登出功能

### 2. PageLoadTest

- **testHomePageLoad**：测试首页加载
- **testDashboardPageLoad**：测试仪表盘页面加载
- **testUserManagementPageLoad**：测试用户管理页面加载

### 3. FunctionalityTest

- **testCreateUser**：测试创建用户功能
- **testSearchFunctionality**：测试搜索功能
- **testDataDisplay**：测试数据显示功能

## 注意事项

- 测试框架使用无头浏览器模式运行，适合在 CI/CD 环境中使用
- 确保测试环境网络能够访问目标系统和 SSO 服务
- 根据实际系统的 HTML 结构调整测试用例中的元素定位器
- 定期更新 WebDriver 版本以匹配浏览器版本
