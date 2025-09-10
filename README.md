Awesome, Sarhan ⚡ This project is turning into something really solid. Below is a **professional and detailed README.md** draft for your **AI Health Consultant Java Project**, including installation, required libraries, and explanations of classes & methods.

---

# 🏥 AI Health Consultant (Java + MySQL + AI API)

## 📌 Description

This project is a **Java-based health consultancy system** that integrates with **AI (via OpenRouter API)** to provide simple medical advice.
It allows you to:

* **Register patients**
* **Take AI-powered consultations**
* **View patient details & consultation history**

The project uses **MySQL** for data persistence and **Gson** for handling JSON responses from the AI API.

---

## ✨ Features

* **Patient Registration** → Adds a new patient to the database with a unique ID.
* **AI Consultation** → Takes symptoms input and retrieves tailored AI advice.
* **Consultation Records** → Stores all consultations with symptoms & AI-generated advice.
* **Patient Lookup** → View patient details and all past consultations.
* **Interactive Console Menu** → Easy-to-use terminal interface.

---

## 🛠 Tech Stack

* **Java (JDK 11 or higher)**
* **MySQL Database**
* **JDBC (MySQL Connector)**
* **Gson (Google JSON library)**
* **OpenRouter AI API**

---

## 📂 Project Structure

```
AI-Health-Consultant/
 ├── Main.java             # Entry point with menu system
 ├── DatabaseManager.java  # Handles all MySQL operations
 ├── AIHelper.java         # Handles API requests to OpenRouter AI
 ├── lib/                  # External libraries (MySQL Connector, Gson)
 └── README.md             # Project documentation
```

---

## ⚙️ Installation & Setup

### 1️⃣ Prerequisites

* Install **Java JDK 11+** → [Download JDK](https://adoptium.net/)
* Install **MySQL Community Server** → [Download MySQL](https://dev.mysql.com/downloads/)
* Install **MySQL Workbench** (optional, for easier DB management).

---

### 2️⃣ Database Setup

Run the following SQL queries in MySQL to create the database & tables:

```sql
CREATE DATABASE aiconsultancy;

USE aiconsultancy;

CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL
);

CREATE TABLE consultations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT,
    symptoms TEXT,
    advice TEXT,
    FOREIGN KEY (patient_id) REFERENCES patients(id)
);
```

---

### 3️⃣ Add Required Libraries

Download and place these `.jar` files in a `lib/` folder inside your project:

* **MySQL Connector/J** → [Download](https://dev.mysql.com/downloads/connector/j/)
* **Gson (Google JSON)** → [Download](https://repo1.maven.org/maven2/com/google/code/gson/gson/2.11.0/gson-2.11.0.jar)

Then add them to your classpath when compiling/running.

---

### 4️⃣ Configure Database Connection

Inside **DatabaseManager.java**, update your MySQL username & password:

```java
private static final String URL = "jdbc:mysql://localhost:3306/aiconsultancy";
private static final String USER = "root";
private static final String PASSWORD = "your_password_here";
```

---

### 5️⃣ Add Your AI API Key

Inside **AIHelper.java**, replace with your own key from [OpenRouter](https://openrouter.ai/):

```java
private static final String API_KEY = "sk-your-key-here";
```

---

### 6️⃣ Compile & Run

From terminal:

```bash
javac -cp ".;lib/*" Main.java DatabaseManager.java AIHelper.java
java -cp ".;lib/*" Main
```

---

## 📜 Classes & Methods

### 🔹 `Main.java`

* `main(String[] args)` → Displays menu & handles user input.

  * `case 1`: Register patient.
  * `case 2`: Take AI consultation.
  * `case 3`: View patient details.
  * `case 0`: Exit program.

---

### 🔹 `DatabaseManager.java`

Handles all **MySQL operations**.

* `connect()` → Connects to MySQL database.
* `registerPatient(String name, int age)` → Inserts new patient and returns generated ID.
* `addConsultation(int id, String symptoms, String advice)` → Saves consultation record.
* `patientExists(int id)` → Checks if a patient exists in DB.
* `viewPatient(int id)` → Displays patient info + consultation history.

---

### 🔹 `AIHelper.java`

Handles **AI API interaction** using HttpClient + Gson.

* `getAdvice(String symptoms)` → Sends symptoms to AI and returns generated advice.

---

## 🚀 Future Improvements

* Add a **Java Swing GUI** for better user experience.
* Add **doctor login system** for patient management.
* Export patient history to **PDF reports**.
* Add **error handling & input validation**.

---

## 📧 Contact

Created by **[SarhanCoderOfTheCentury](https://github.com/SarhanCoderOfTheCentury)**.
Feel free to fork, improve, and contribute!

---

⚡ Would you like me to also write a **ready `.gitignore` file** for this Java project (so your `lib/`, compiled `.class` files, and sensitive stuff like API keys aren’t pushed to GitHub)?
