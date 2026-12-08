# Experiment: Selenium WebDriver Login Automation

## 1. Aim

To automate a login page using Selenium WebDriver with Java, Maven, and JUnit 5, and verify whether the login is successful.

## 2. Software Requirements

- Java JDK 17 or later
- Apache Maven
- Google Chrome
- Visual Studio Code (or any Java IDE)
- Internet connection for downloading Maven dependencies

## 3. Technologies Used

- Java
- Selenium WebDriver 4.27.0
- JUnit Jupiter 5.11.4
- Maven
- Maven Surefire Plugin 3.5.2
- HTML, CSS, and JavaScript

## 4. Project Structure

Create the following folder structure:

```text
SeleniumLab/
│
├── pom.xml
├── .gitignore
│
└── src/
    └── test/
        ├── java/
        │   └── MyFirstTest.java
        │
        └── resources/
            └── index.html
```

## 5. Step-by-Step Implementation

### Step 1: Create the Project Folder

Open Terminal and execute:

```bash
mkdir SeleniumLab
cd SeleniumLab
```

### Step 2: Create the Required Directories

```bash
mkdir -p src/test/java
mkdir -p src/test/resources
```

### Step 3: Create the Maven Configuration

Create a file named `pom.xml` in the root folder.

**Code: pom.xml**

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>com.selenium</groupId>
    <artifactId>SeleniumLab</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>

        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>4.27.0</version>
        </dependency>

        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.11.4</version>
            <scope>test</scope>
        </dependency>

    </dependencies>

    <build>
        <plugins>

            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.5.2</version>
            </plugin>

        </plugins>
    </build>

</project>
```

### Step 4: Create the HTML Login Page

Inside `src/test/resources`, create a file named `index.html`.

**Code: index.html**

```html
<!DOCTYPE html>
<html>
<head>
    <title>Selenium Login Page</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            margin-top: 100px;
        }

        input {
            padding: 10px;
            margin: 8px;
        }

        button {
            padding: 10px 20px;
            cursor: pointer;
        }

        #result {
            margin-top: 20px;
            font-weight: bold;
        }
    </style>
</head>

<body>

    <h2>Student Login</h2>

    <input type="text"
           id="username"
           placeholder="Enter Username">

    <br>

    <input type="password"
           id="password"
           placeholder="Enter Password">

    <br>

    <button id="login" onclick="checkLogin()">
        Login
    </button>

    <div id="result"></div>

    <script>
        function checkLogin() {

            const username =
                document.getElementById("username").value;

            const password =
                document.getElementById("password").value;

            const result =
                document.getElementById("result");

            if (username === "student" &&
                password === "Password123") {

                result.innerText = "Welcome, student!";
                result.style.color = "green";

            } else {

                result.innerText = "Invalid credentials.";
                result.style.color = "red";
            }
        }
    </script>

</body>
</html>
```

### Step 5: Create the Selenium Test Program

Inside `src/test/java`, create a Java file named `MyFirstTest.java`.

**Code: MyFirstTest.java**

```java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyFirstTest {

    WebDriver driver;

    @Test
    public void testLogin() throws Exception {

        // Launch Chrome browser
        driver = new ChromeDriver();

        // Load the local HTML login page
        String page = getClass()
                .getClassLoader()
                .getResource("index.html")
                .toURI()
                .toString();

        driver.get(page);

        // Maximize browser window
        driver.manage().window().maximize();

        // Enter username
        driver.findElement(By.id("username"))
                .sendKeys("student");

        // Enter password
        driver.findElement(By.id("password"))
                .sendKeys("Password123");

        // Click login button
        driver.findElement(By.id("login")).click();

        // Read login result
        String result = driver.findElement(By.id("result"))
                .getText();

        System.out.println("Login Result: " + result);

        // Verify successful login
        assertTrue(result.contains("Welcome"));

        System.out.println("TEST PASSED!");
    }

    @AfterEach
    public void closeBrowser() {

        // Close browser after test execution
        if (driver != null) {
            driver.quit();
        }
    }
}
```

### Step 6: Create the .gitignore File

Create `.gitignore` in the project root.

```text
target/
.idea/
.vscode/
.DS_Store
```

This prevents generated Maven files and editor-specific files from being uploaded to GitHub.

### Step 7: Execute the Selenium Test

Open Terminal in the project root directory and execute:

```bash
mvn test -Dtest=MyFirstTest
```

Maven automatically downloads the required dependencies, compiles the Java test, and executes it using JUnit.

Google Chrome launches automatically through Selenium WebDriver.

### Step 8: Verify the Output

**Valid Login Credentials**

| Field | Value |
|---|---|
| Username | student |
| Password | Password123 |

**Expected Browser Output**

```text
Welcome, student!
```

**Expected Terminal Output**

```text
Login Result: Welcome, student!
TEST PASSED!

Tests run: 1
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

## 6. Working Procedure

1. Maven reads the project dependencies from `pom.xml`.
2. Selenium WebDriver launches Google Chrome.
3. The local HTML login page is opened.
4. Selenium locates the username and password fields using their element IDs.
5. The test enters the valid login credentials.
6. Selenium clicks the Login button.
7. JavaScript validates the entered credentials.
8. Selenium retrieves the displayed login result.
9. JUnit verifies the result using `assertTrue()`.
10. The browser is closed after test execution.

## 7. Result

The Selenium WebDriver login automation was successfully implemented and executed using Java, Maven, and JUnit 5.

The test successfully entered valid credentials, verified the welcome message, and completed with **BUILD SUCCESS**.

## 8. Important Note

The experiment title in the lab instructions mentions Static Code Analysis and Quality Gate Integration with SonarQube. However, the implementation steps followed here perform Selenium WebDriver login automation. SonarQube analysis and quality gate integration are not implemented in this version.