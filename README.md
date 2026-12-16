## Jenkins CI Integration

This project is integrated with Jenkins for automated execution of UI Smoke and UI Regression test suites.

### Jenkins Pipeline Jobs

| Jenkins Job | Test Suite | Maven Profile | Execution |
|---|---|---|---|
| UIHRM-Smoke | Smoke Tests | `smoke` | `mvn clean test -Psmoke` |
| UIHRM-Regression | Regression Tests | `regression` | `mvn clean test -Pregression` |

### Pipeline Implementation

- Configured separate Jenkins Pipeline jobs for Smoke and Regression execution.
- Integrated the GitHub repository with Jenkins using Git SCM.
- Used dedicated Jenkinsfiles for the two execution pipelines.
- Configured JDK and Maven tools in Jenkins.
- Used Maven profiles to select the appropriate TestNG groups.
- Configured Jenkins test-result publication using Maven Surefire XML reports.

### Execution Flow

GitHub Repository → Jenkins SCM Checkout → Maven Build → TestNG Group Selection → Selenium WebDriver Execution → Test Reports

### Jenkins Pipeline Files

- `UIHRMAutomationFramework/Jenkinsfile` – UI Smoke pipeline.
- `UIHRMAutomationFramework/Jenkinsfile-regression` – UI Regression pipeline.

## Jenkins UI Smoke Execution Evidence

### Pipeline Execution
<img width="1920" height="758" alt="ui-smoke-pipeline" src="https://github.com/user-attachments/assets/52412653-0b0d-47e6-b072-8bdd676c29c0" />

### Test Execution Results
<img width="1920" height="746" alt="ui-smoke-test-results" src="https://github.com/user-attachments/assets/2512dc5e-6072-45ab-8c19-6e6759cbcdf6" />

### Complete Console Output
[View UI Smoke Jenkins Console Log](UIHRMAutomationFramework/docs/jenkins/ui-smoke-console.txt)

## Jenkins UI Regression Execution Evidence

### Pipeline Execution
![UI Regression Pipeline](UIHRMAutomationFramework/docs/jenkins/ui-regression-pipeline.png)

### Test Execution Results
![UI Regression test Results](UIHRMAutomationFramework/docs/jenkins/ui-regression-test-results.png)

### Complete Console Output
[View UI Regression Jenkins Console Log](UIHRMAutomationFramework/docs/jenkins/ui-regression-console.txt)



