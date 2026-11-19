# 🚀 Automation Testing

Selenium WebDriver automation scripts in Java — covering e-commerce workflows, dynamic UI interactions, browser alerts, and the Page Object Model (POM) pattern.

---

## 📂 Project Structure

```
├── Amazon.java                              # Amazon.in e-commerce end-to-end test
├── DemoQAActions.java                       # DemoQA dynamic properties, resize & alerts test
├── pom.xml                                  # Maven dependencies & configuration
├── src/
│   ├── main/java/com/demoqa/pages/
│   │   ├── BasePage.java                    # Base page with common WebDriver utilities
│   │   └── TextBoxPage.java                 # Page Object for DemoQA Text Box page
│   └── test/java/com/demoqa/tests/
│       └── DemoQATest.java                  # JUnit 5 test for Text Box page
├── .gitignore
└── LICENSE
```

---

## 🧪 Test Scripts

### 1. `Amazon.java` — E-Commerce End-to-End Test
Automates a full purchase flow on [Amazon.in](https://www.amazon.in):
- 🔍 Search for a product ("Samsung Galaxy M37")
- 📄 Open the first search result
- 🎛️ Select a product variant (8GB / 128GB)
- 🛒 Add to cart and navigate to the cart page

**Key Concepts:** Explicit Waits · JavascriptExecutor · XPath Locators

---

### 2. `DemoQAActions.java` — UI Interactions & Alerts Test
Automates multiple interaction scenarios on [DemoQA](https://demoqa.com):

| Scenario | What it tests |
|---|---|
| **Dynamic Properties** | Wait for elements to become visible/enabled, detect CSS class changes |
| **Resizable** | Drag-and-resize a constrained box using `Actions` class |
| **Alerts** | Handle simple, timed, confirm, and prompt JavaScript alerts |

**Key Concepts:** Actions API · Alert Handling · Dynamic Waits

---

### 3. `DemoQATest.java` — Page Object Model Test
Structured test using the **POM pattern** for the [DemoQA Text Box](https://demoqa.com/text-box) page:
- `BasePage.java` — Reusable WebDriver utilities (waits, clicks)
- `TextBoxPage.java` — Page-specific locators and actions
- `DemoQATest.java` — JUnit 5 test class

**Key Concepts:** Page Object Model · JUnit 5 · WebDriverManager

---

## ⚙️ Tech Stack

| Tool | Purpose |
|---|---|
| **Java** | Programming language |
| **Selenium WebDriver** | Browser automation |
| **JUnit 5** | Test framework |
| **Maven** | Build & dependency management |
| **WebDriverManager** | Automatic driver setup |
| **Google Chrome** | Target browser |

---

## 🛠️ Prerequisites

- **Java 11+** installed
- **Apache Maven** installed and on system PATH
- **Google Chrome** browser

---

## ▶️ How to Run

```bash
# Run the POM-based tests via Maven
mvn test

# Run standalone scripts directly
javac -cp "selenium-jars/*" Amazon.java && java -cp ".;selenium-jars/*" Amazon
javac -cp "selenium-jars/*" DemoQAActions.java && java -cp ".;selenium-jars/*" DemoQAActions
```

---

## 📌 Features

- ✅ **Page Object Model** — Clean separation of page logic and test logic
- ✅ **Explicit Waits** — Robust handling of dynamic/async elements
- ✅ **Actions API** — Mouse hover, drag-and-drop, click-and-hold
- ✅ **Alert Handling** — Simple, confirm, prompt, and timed alerts
- ✅ **JavascriptExecutor** — Scroll-into-view and JS-based interactions
- ✅ **WebDriverManager** — Zero manual driver configuration

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).
