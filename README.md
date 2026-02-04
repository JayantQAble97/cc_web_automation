# 🚀 Test Automation Framework

## 📌 Overview
This is a **Java-based** test automation framework designed for scalable and maintainable UI testing.  
It leverages modern tools and design patterns for cross-browser and cross-platform execution.

**Tech Stack:**
- **Maven** — Build & dependency management
- **Selenium WebDriver** — Browser automation
- **Cucumber** — BDD (Behavior Driven Development)
- **JUnit** — Test execution framework

---

## 📂 Project Structure

```
.
├── src
│   └── test
│       ├── java
│       │   ├── stepdefinitions/   # Step definitions for Cucumber
│       │   ├── hooks/             # Setup & teardown hooks
│       │   ├── pages/             # Page Object Model classes
│       │   └── runners/           # Test runner classes
│       └── resources
│           ├── features/          # Cucumber feature files
│           ├── config/            # Configuration files (e.g., config.properties)
│           └── testdata/          # Test data files
└── pom.xml                        # Maven dependencies & plugins
```

---

## ▶ Running Tests

### 1️⃣ Run All Tests
```sh
mvn clean install
mvn test
```

### 2️⃣ Run Tests with Specific Tag
```sh
mvn test -Dcucumber.filter.tags="@smoke"
```

---

## 📊 Reports
After execution, open:
```
target/cucumber-reports.html
```
in your browser to view the test results.

---

## 💻 Running Tests Locally
1. In `src/test/resources/config/config.properties`:
   ```properties
   browser=chrome
   remote=false
   ```
2. Execute:
   ```sh
   mvn test
   ```

---

## ☁ Running Tests on LambdaTest
1. Update `config.properties`:
   ```properties
   remote=true
   username=<your-lambdatest-username>
   accessKey=<your-lambdatest-access-key>
   ```
2. Set browser/device capabilities as per [LambdaTest Capabilities Generator](https://www.lambdatest.com/capabilities-generator/).
3. Run:
   ```sh
   mvn test
   # or with tags
   mvn test -Dcucumber.filter.tags="@smoke"
   ```

---

## 🌐 Changing Test Environment
- Modify `src/test/resources/config/config.properties` for:
    - `baseUrl`
    - `browser`
    - `credentials`
- **Optional:** Use Maven profiles in `pom.xml` for multiple environments:
  ```sh
  mvn test -Pqa
  ```

---

## 🛠 Troubleshooting
- Run `mvn clean install` to ensure dependencies are up to date.
- Check Cucumber tag syntax (`@tagName` — no spaces).
- For LambdaTest:
    - Verify browser/device availability.
    - Check account concurrency limits.
- Ensure `config.properties` is correctly configured for the intended environment.

---

## 📬 Contact
For issues or questions, raise a ticket or contact the **framework maintainer**.
