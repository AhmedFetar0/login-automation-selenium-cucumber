# Login Automation: Selenium + Java + Cucumber

BDD tests for the [Practice Test Automation login page](https://practicetestautomation.com/practice-test-login/),
built with Selenium, Cucumber and the Page Object Model.

## Test cases

| # | Scenario | Credentials | Expected |
|---|----------|-------------|----------|
| 1 | Positive login | `student` / `Password123` | Success URL, "Congratulations" text, **Log out** button visible |
| 2 | Wrong username | `incorrectUser` / `Password123` | Error: `Your username is invalid!` |
| 3 | Wrong password | `student` / `incorrectPassword` | Error: `Your password is invalid!` |

## Run

Requires JDK 21+, Maven and Chrome.

```bash
mvn test
```

## Structure

```
src/test/
├── java/loginautomation/
│   ├── runners/RunCucumberTest.java   # Runs Cucumber via JUnit
│   ├── steps/LoginSteps.java          # Step definitions + assertions
│   └── pages/
│       ├── LoginPage.java             # Login page locators and actions
│       └── LoggedInPage.java          # Success page checks
└── resources/features/login.feature   # Test cases in Gherkin
```

##  Notes

- **Page Object Model.** Locators live in one class per page, so steps only call page methods and assert.
- **Scenario Outline** for the two negative cases: same steps, different data.
- **Explicit wait** for the error message: it's revealed by JavaScript just after Submit, so an instant check failed. Waits for visibility instead of `Thread.sleep`.
- **Fresh browser per scenario**, closed by an `@After` hook even when a test fails.
- **Two-step "displayed" checks (Log out button, error message):** each first asserts the element exists, then that it's visible, with a separate failure message for each.
