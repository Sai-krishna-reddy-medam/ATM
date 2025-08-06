# 🏧 ATM Simulation in Java

This is a simple **ATM simulation program** written in Java that runs on the command line. It allows a user to check balance, withdraw funds, and deposit money with basic validations.

## 📌 Features

- ✅ Check account balance  
- ✅ Withdraw money (with insufficient balance and negative input validation)  
- ✅ Deposit money (with positive input validation)  
- ✅ Menu-based user interface  
- ✅ Infinite loop until user exits  

## 💻 How It Works

Upon running the program, the user is shown a menu with the following options:

--- ATM Menu ---

1. Check Balance

2. Withdraw

3. Deposit

4. Exit


- Choosing `1` will display the current balance.
- Choosing `2` will ask for a withdrawal amount and validate it against current balance and valid input.
- Choosing `3` will prompt for a deposit amount and ensure it's a valid positive number.
- Choosing `4` will exit the program with a thank-you message.

## 🧮 Initial Balance

The default balance is set to **₹100,000** (or 100000 units).

## 📂 File Structure


## 🚀 How to Run

1. Clone the repository or copy the `ATM.java` file.
2. Compile the Java file:

```bash
javac ATM.java

java ATM

🛡️ Input Validations
Withdrawal is only allowed if the amount is:

Greater than 0

Less than or equal to the current balance

Deposit is only accepted if the amount is:

Greater than 0

📚 Requirements
Java JDK 8 or above

📄 License
This project is open-source and available under the MIT License.

