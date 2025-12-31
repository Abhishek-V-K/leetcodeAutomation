# 💻 LeetCode UI Automation Framework

🎥 **Demo Video**  
[![Demo](https://img.youtube.com/vi/Mw9aWcKpNs4/0.jpg)](https://youtu.be/Mw9aWcKpNs4)


## 📌 Project Overview
This project implements a **UI automation framework** to validate key user journeys on the **LeetCode platform** using **Selenium WebDriver with Java**.  
The automation focuses on **navigation validation, content verification, and access control checks** for problem listings and submissions without user authentication.

---

## 🚀 Key Functional Coverage
- Validated **homepage navigation** and verified correct URL redirection.
- Automated **“View Questions”** workflow and validated navigation to the **problemset page**.
- Verified presence and correctness of **popular problem titles** on the problem list page.
- Automated navigation to a specific problem (**Two Sum**) and validated the URL pattern.
- Verified **restricted access behavior** by asserting the **“Register or Sign In”** prompt when accessing submissions without login.

---

## 🧱 Design & Implementation
- Implemented a **class-based test structure** with centralized driver initialization and cleanup.
- Used **WebDriverManager** to automatically manage ChromeDriver binaries.
- Configured **ChromeOptions and LoggingPreferences** to capture browser and driver-level logs.
- Applied both **implicit waits** and **explicit waits (WebDriverWait)** for reliable synchronization.

---

## ⏳ Synchronization & Validation Strategy
- Used **implicit waits** for global element availability.
- Applied **explicit waits** for dynamically loaded UI elements.
- Implemented multiple validation techniques:
  - URL validation
  - Element visibility checks
  - Text content verification

---

## 🧪 Test Execution Flow
- Designed test cases as **independent reusable methods** (`testCase01` to `testCase04`).
- Executed tests sequentially using a **controller class (`App`)**.
- Ensured proper resource cleanup using `driver.close()` and `driver.quit()`.

---

## 🛠️ Tools & Technologies Used
- **Language:** Java  
- **Automation Tool:** Selenium WebDriver  
- **Driver Management:** WebDriverManager  
- **Browser:** Google Chrome  
- **Wait Strategy:** Implicit Wait, Explicit Wait  
- **Logging:** Browser & Driver Logs  

---

## 🖼️ Tools & Frameworks Overview

<p align="left"> <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="Java" width="40" height="40"/> <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/selenium/selenium-original.svg" alt="Selenium" width="40" height="40"/> <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/chrome/chrome-original.svg" alt="Chrome" width="40" height="40"/> <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/intellij/intellij-original.svg" alt="IntelliJ IDEA" width="40" height="40"/> <img src="https://avatars.githubusercontent.com/u/12528662?s=200&v=4" alt="TestNG" width="40" height="40"/> </p>

---
