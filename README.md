# Software Testing Projects

[![Unit tests](https://github.com/ana-spiric/software-testing/actions/workflows/unit-tests.yml/badge.svg)](https://github.com/ana-spiric/software-testing/actions/workflows/unit-tests.yml)

Testing projects from the _Software Testing and Quality_ course at the Faculty of Electrical Engineering, University of Banja Luka. They cover three levels of testing: **unit tests**, **API tests** and **UI tests**, plus a written **bug report**.

| Part                              | What is tested                        | Tools                                    |
| --------------------------------- | ------------------------------------- | ---------------------------------------- |
| [Unit tests](unit-tests)          | Calculator classes in Java            | JUnit 5, Hamcrest, Maven, GitHub Actions |
| [API tests](ui-api-tests/postman) | REST API of a student management app  | Postman                                  |
| [UI tests](ui-api-tests/selenium) | Angular client of the same app        | Selenium WebDriver, JUnit 4, Maven       |
| [Bug report](BUG_REPORT.md)       | 8 bugs found in the app (2 API, 6 UI) |                                          |

---

## 1. Unit tests (JUnit 5)

46 test cases for a `Calculator` and a `CalculatorAdvanced` class: basic arithmetic, powers, factorial, and Armstrong and perfect number checks.

- **Parameterized tests** (`@ParameterizedTest`, `@MethodSource`) for many inputs per method
- **Boundary values**: zero, negative numbers, and the factorial range limits 0 and 10
- **Exception testing**: division by zero, unsupported operations, numbers out of range
- **Hamcrest matchers** (`assertThat`, `is`, `anyOf`, `lessThan`, …)
- Tests run automatically on every push with **GitHub Actions**

```bash
cd unit-tests
mvn test
```

```
Tests run: 46, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## 2. API tests (Postman)

A Postman collection with 22 requests covering create, read, update and delete operations. Each request has test scripts that check status codes, response values and data types.

The tests always check the **correct** behavior, so each failing test points to a real bug. Two API bugs were found: updates overwrite the student name with the branch value, and deletes return `200 OK` without deleting anything.

**Result: 11 passed, 11 failed. All 11 failures are caused by [BUG-01 and BUG-02](BUG_REPORT.md#api-bugs).**

![Postman run summary](ui-api-tests/postman/screenshots/postman-summary.png)
![Postman failed tests](ui-api-tests/postman/screenshots/postman-failed.png)

## 3. UI tests (Selenium)

16 UI tests, recorded with Selenium IDE and exported to Java (JUnit 4). They add, update and delete students through the web form and check the values in the table.

Example: `Add2checkNameTest` catches a bug where the letter "a" is appended to every new student name.

![Selenium test catching a bug](ui-api-tests/selenium/screenshots/selenium-bug-found.png)

```bash
cd ui-api-tests/selenium
mvn test -Dtest=Add1ValidTest
mvn test -Dtest=Add2checkNameTest
```

> **Note:** The tests depend on each other and are meant to run one by one in the numbered order (`Add1` → `Update16`), starting from an empty student list. This was my first experience with UI test automation. Possible improvements are a test suite with a fixed order, explicit waits and the Page Object pattern.

## About the application under test

The student management app (Angular client and Spring Boot API) was provided by the course as an intentionally faulty system to be tested. It is **not included in this repository**, so the API and UI tests can't be run without it. The test code, the Postman collection, the screenshots and the bug report document the work.

## Project structure

```
software-testing
├── BUG_REPORT.md
├── unit-tests
│   ├── pom.xml
│   ├── src        # classes under test
│   └── tests      # JUnit 5 tests
└── ui-api-tests
    ├── postman    # Postman collection + screenshots
    └── selenium   # Selenium tests (pom.xml, src, screenshots)
```

## Author

**Ana Spiric** · [GitHub](https://github.com/ana-spiric)
