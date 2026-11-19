# DemoQA Selenium Automation Project

This project is a professional-grade Selenium automation suite for testing the [DemoQA Text Box](https://demoqa.com/text-box) page. It is built using **Java**, **Maven**, and the **Page Object Model (POM)** pattern.

## Features
- **Page Object Model**: Separates page-specific logic from test logic for better maintainability.
- **WebDriverManager**: Automatically handles driver executables (no manual path setup).
- **Explicit Waits**: Robust handling of asynchronous elements.
- **JUnit 5**: Modern testing framework for assertions and life-cycle management.

## Prerequisites
- **Java 11 or higher** (Detected: Java 25)
- **Apache Maven** installed and configured in system PATH.
- **Google Chrome** browser.

## Project Structure
- `src/main/java/pages/`: Contains Page Objects (`BasePage`, `TextBoxPage`).
- `src/test/java/tests/`: Contains Test Classes (`DemoQATest`).
- `pom.xml`: Project dependencies and configuration.

## How to Run
1. Open a terminal in the `Project2` directory.
2. Run the following command:
   ```bash
   mvn test
   ```

---

## How to Upload to your GitHub Profile

Since you want to showcase this on your GitHub, follow these steps:

### 1. Initialize Git in Project 2
Open your terminal in `C:\Users\Almost Gudboy\Desktop\Portfolio\Project2` and run:
```bash
git init
```

### 2. Create a `.gitignore`
It's important not to upload temporary files. Create a file named `.gitignore` with:
```text
target/
.idea/
*.iml
.vscode/
```

### 3. Commit the code
```bash
git add .
git commit -m "Add professional Selenium automation project for DemoQA"
```

### 4. Push to GitHub
1. Go to [GitHub](https://github.com/new) and create a new repository called `demoqa-automation`.
2. Copy the repository URL (e.g., `https://github.com/your-username/demoqa-automation.git`).
3. Back in your terminal, run:
```bash
git remote add origin YOUR_REPOSITORY_URL
git branch -M main
git push -u origin main
```

### Option B: Upload via GitHub Website (No Git installed)
If you don't have Git installed on your computer, you can still upload your code:
1. Create a new repository on [GitHub](https://github.com/new) called `demoqa-automation`.
2. On the main page of your new repository, click the **"uploading an existing file"** link.
3. Drag and drop all the files from `C:\Users\Almost Gudboy\Desktop\Portfolio\Project2` into the browser.
4. Add a commit message (e.g., "Initial commit") and click **Commit changes**.

---

> [!TIP]
> Make sure to install [Git for Windows](https://git-scm.com/download/win) if you want to use the command line in the future!
 
