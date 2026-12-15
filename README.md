# 🏦 Banking Console Application

\<p align="center">
&#x20; \<img src="[https://img.shields.io/badge/Java-Programming-orange?style=for-the-badge&logo=openjdk&logoColor=white](https://img.shields.io/badge/Java-Programming-orange?style=for-the-badge\&logo=openjdk\&logoColor=white)" />
&#x20; \<img src="[https://img.shields.io/badge/Project-Console%20Based-blue?style=for-the-badge](https://img.shields.io/badge/Project-Console%20Based-blue?style=for-the-badge)" />
&#x20; \<img src="[https://img.shields.io/badge/Status-Completed-success?style=for-the-badge](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)" />
\</p>

\<p align="center">
&#x20; A menu-driven Banking Management System developed using Core Java, demonstrating Object-Oriented Programming, transaction management, and file handling.
\</p>

---

## 📌 About The Project

The **Banking Console Application** is a Java-based project that simulates basic banking operations through an interactive command-line interface.

The application allows users to create bank accounts, deposit money, withdraw funds, check account balances, and view transaction statements.

It also implements file handling to store account information permanently, ensuring that account details are available even after restarting the application.

This project was developed to strengthen practical knowledge of Java programming, OOP principles, Collections Framework, exception handling, and data persistence.

## ✨ Features

- **Create Bank Account** – Register new bank accounts with unique account numbers.
- **Deposit Money** – Add money to an existing account with input validation.
- **Withdraw Money** – Withdraw money while checking available balance.
- **Check Balance** – View the current balance of an account.
- **Transaction History** – Display deposit and withdrawal records.
- **Transaction Timestamps** – Record the date and time of each successful transaction.
- **Display All Accounts** – View all registered bank accounts.
- **File-Based Storage** – Save account information in a local text file.
- **Automatic Data Loading** – Load previously saved accounts when the application starts.
- **Input Validation** – Handle invalid amounts, duplicate account numbers, and insufficient balances.
- **File Error Handling** – Handle missing or corrupted account files without crashing.

## 🛠️ Technologies Used

| Technology         | Application                        |
| ------------------ | ---------------------------------- |
| Java               | Core application development       |
| OOP                | Classes, objects, encapsulation    |
| ArrayList          | Store accounts and transactions    |
| Enum               | Define transaction types           |
| LocalDateTime      | Record transaction timestamps      |
| File Handling      | Read and write account information |
| Exception Handling | Handle file and input errors       |
| Scanner            | Accept user input                  |

## 📂 Project Structure

```text
Banking-console-app/
│
├── Main.java              # Main application and menu
├── Account.java           # Account operations and statements
├── Transaction.java       # Transaction information
├── TransactionType.java   # Deposit and withdrawal enum
├── FileStorage.java       # Save and load account details
│
├── accounts.txt           # Persistent account storage
└── README.md
```

## ⚙️ Application Workflow

1. The application starts and checks for the `accounts.txt` file.
2. Previously saved account details are loaded into an ArrayList.
3. Users interact with the banking system through a menu-driven interface.
4. Every successful deposit or withdrawal updates the account balance.
5. A transaction record is created with its type, amount, and timestamp.
6. Users can view their transaction statements during the session.
7. When the user exits, all account information is saved to `accounts.txt`.

## 💾 Data Persistence

The application uses a simple text-based storage system to maintain account information.

**Sample `accounts.txt`:**

```text
101,Abhay,5000.0
102,Rahul,8000.0
103,Aman,3000.0
```

Account information is automatically loaded on startup and saved on exit.

**Note:** Transaction history is currently maintained in memory and is not permanently stored between application sessions.

## 🚀 Getting Started

Follow these steps to run the project locally.

### Prerequisites

- Java Development Kit (JDK 8 or above)
- VS Code, IntelliJ IDEA, or any Java-supported IDE
- Basic knowledge of Java

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/abhaykeshari/Banking-console-app.git
```

**2. Navigate to the project directory**

```bash
cd Banking-console-app
```

**3. Compile the Java files**

```bash
javac *.java
```

**4. Run the application**

```bash
java Main
```

## 📋 Available Operations

| Option | Operation                   |
| ------ | --------------------------- |
| 1      | Create Account              |
| 2      | Deposit Money               |
| 3      | Withdraw Money              |
| 4      | Check Balance               |
| 5      | Print Transaction Statement |
| 6      | Display All Accounts        |
| 7      | Exit Application            |

## 📸 Application Preview

The application provides a simple, interactive console interface where users can select banking operations using a numbered menu.

*You can add screenshots of your application here to demonstrate the menu, deposit/withdrawal operations, and transaction statements.*

## 🧠 Concepts Learned

Through this project, I gained practical experience with:

- Object-Oriented Programming in Java.
- Encapsulation and class-based design.
- Constructors and methods.
- Java Collections Framework.
- Enums and Java Date-Time API.
- File I/O operations.
- Exception handling and input validation.
- Designing menu-driven applications.
- Implementing basic data persistence.

## 🔮 Future Enhancements

- User authentication and secure login.
- Permanent transaction history storage.
- Money transfer between accounts.
- MySQL database integration using JDBC.
- Account deletion and account updates.
- Improved security and transaction validation.
- GUI-based banking interface.

## 👨‍💻 Developer

**Abhay Kesharwani**

Java Backend Developer | BCA Student

- GitHub: [@abhaykeshari](https://github.com/abhaykeshari)

---

\<p align="center">   If you find this project interesting, consider giving it a ⭐! \</p>

\<p align="center">   \<b>Built with Java ☕ | Learning by Building\</b> \</p>
