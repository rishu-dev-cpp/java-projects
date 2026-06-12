# 🔔 IIIT Ranchi Notice Board Notifier Bot

A lightweight, automated Java-based web scraping application that monitors the official IIIT Ranchi notice board and sends instant push notifications to a Telegram Channel/Group whenever a new announcement is posted.

---

## 🚀 Features & Technical Highlights

- **Automated Web Scraping:** Uses the **Jsoup** library to parse and extract data from the college's notice board HTML structure.
- **State Persistence (Anti-Spam Mechanism):** Tracks the last notified update via a local history checkpoint (`last_notice.txt`). The system triggers an alert **only** when a new unique link is detected, completely avoiding duplicate notifications.
- **Instant Alerting:** Integrated directly with the **Telegram Bot API** using standard HTTP POST requests to broadcast formatted markdown alerts to student groups instantly.

---

## 📸 System in Action

*(Add your short video, demo GIF, or screenshots here to showcase the project!)*
- **Terminal Execution:** `[Insert Screenshot/GIF of terminal showing "New notice detected" or "No new notices"]`
- **Telegram Live Alert:** `[Insert Screenshot of your Telegram group showing the formatted message with Title, Date, and PDF Link]`

---

## 🛠️ Tech Stack & Dependencies

- **Language:** Java 
- **Build Tool:** Apache Maven
- **Core Library:** Jsoup (for HTML Parsing & HTTP connections)

---

## 🏃‍♂️ How to Run Locally

1. Clone the repository or navigate to the project directory.
2. Open `App.java` and replace `YOUR_BOT_TOKEN_HERE` and `YOUR_CHAT_ID_HERE` with your actual Telegram Bot credentials.
3. Execute the following command in your terminal:

```bash
mvn clean compile exec:java -Dexec.mainClass="com.college.App"