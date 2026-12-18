# 🍔 FoodOrderingQA-Automation

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=java" />
  <img src="https://img.shields.io/badge/Selenium-4.39.0-green?logo=selenium" />
  <img src="https://img.shields.io/badge/TestNG-7.11.0-red" />
  <img src="https://img.shields.io/badge/Maven-Build-blue?logo=apachemaven" />
  <img src="https://img.shields.io/badge/QA-Automation-purple" />
</p>

## 📌 About the Project

FoodOrderingQA-Automation is a web application automation testing project developed using **Java, Selenium WebDriver, and TestNG**.

The project automates functional testing of a food ordering website to verify its functionality, validate user interactions, and ensure that important features work correctly.

It covers different testing scenarios, including homepage validation, food menu verification, adding items to the cart, customer details validation, booking validation, and end-to-end testing.

## 🎯 Project Objectives

- 🤖 Automate functional testing using Selenium WebDriver.
- 🧪 Validate important features of a food ordering website.
- 🛒 Test food menu and add-to-cart functionality.
- 📝 Verify customer details and booking validation.
- 🔍 Identify application errors through automated test cases.
- 📊 Execute and manage test cases using TestNG.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| ☕ Java 17 | Programming Language |
| 🌐 Selenium WebDriver 4.39.0 | Browser Automation |
| 🧪 TestNG 7.11.0 | Test Framework |
| 📦 Maven | Dependency Management |
| 🌍 Google Chrome | Web Browser |
| 💻 Eclipse IDE | Development Environment |

## 🧪 Test Cases Covered

| Test Class | Testing Purpose |
|---|---|
| 🏠 HomePageTest | Homepage functionality |
| 🍕 FoodMenuTest | Food menu verification |
| 🛒 AddToCartTest | Add-to-cart functionality |
| 👤 CustomerDetailsTest | Customer details testing |
| ✅ BookingValidationTest | Booking form validation |
| 🔄 BookingEndToEndTest | Complete booking workflow |

## 📂 Project Structure

```text
FoodOrderingA/
│
├── pom.xml
├── testng.xml
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/task/FoodOrderingA/
│   │           └── App.java
│   │
│   └── test/
│       ├── java/
│       │   └── com/food/tests/
│       │       ├── BaseTest.java
│       │       ├── HomePageTest.java
│       │       ├── FoodMenuTest.java
│       │       ├── AddToCartTest.java
│       │       ├── CustomerDetailsTest.java
│       │       ├── BookingValidationTest.java
│       │       └── BookingEndToEndTest.java
│       │
│       └── resources/
│           ├── food.html
│           └── style.css
│
└── test-output/
    └── TestNG Reports
```

## ⚙️ Prerequisites

Before running the project, make sure you have installed:

- ☕ Java JDK 17 or above
- 📦 Apache Maven
- 🌍 Google Chrome Browser
- 💻 Eclipse IDE or another Java IDE

## 🚀 How to Run the Project

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/FoodOrderingQA-Automation.git
```

### 2️⃣ Open the Project

Open Eclipse IDE and import the project as an Existing Maven Project.

### 3️⃣ Update Maven Dependencies

Right-click the project and select:

```text
Maven → Update Project
```

### 4️⃣ Run the Test Suite

Right-click `testng.xml` and select:

```text
Run As → TestNG Suite
```

### 5️⃣ View Test Results

After execution, check the `test-output` folder for the generated TestNG reports.

## 📊 Testing Framework

The project uses TestNG annotations to manage the test execution lifecycle.

- `@BeforeMethod` – Opens the browser and loads the website before each test.
- `@Test` – Executes individual test cases.
- `@AfterMethod` – Closes the browser after each test.

The `BaseTest` class provides common browser setup and teardown functionality to reduce code duplication.

## 💡 Key Learning Outcomes

- Practical experience with Selenium WebDriver.
- Understanding of automated functional testing.
- Browser handling and web element interaction.
- Test case creation and execution using TestNG.
- Maven project setup and dependency management.
- Basic QA automation framework design.

## 👨‍💻 Author

**Your Name**

🔗 GitHub: https://github.com/YOUR-USERNAME

## ⭐ Support

If you find this project useful, please give it a ⭐ on GitHub!

---

<p align="center">
  🍔 Food Ordering QA Automation | Built with Java & Selenium
</p>
