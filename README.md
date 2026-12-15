# CS5003 Banking System

A console-based Java banking application (CS5003 coursework).

## How to run

**Requirements:** JDK 17 or newer (tested with JDK 21).
**Main file:** `Main.java`

### Option A: from a terminal
1. Download or clone this repository.
2. Open a terminal in the project folder.
3. Compile: `javac *.java`
4. Run: `java Main`

### Option B: in IntelliJ IDEA / NetBeans / VS Code
1. Open the project folder in the IDE.
2. Open `Main.java`.
3. Click **Run** (the green ▶ button next to `main`).
4. Use the menu in the console window at the bottom of the IDE.

## Menu
| Option | Functionality |
|---|---|
| 1 | Create a new account (F1) |
| 2 | Display all accounts (F2) |
| 3 | Delete an account by account number, using linear search (F3) |
| 4 / 5 | Deposit / Withdraw (F4) |
| 6 | Show the last 4 activities sorted by amount, using selection sort (F5) |
| 7 / 8 | Save to / load from `accounts.txt` (additional feature) |
| 0 | Exit |

## Classes
- `Main`: console user interface (F6) and input validation
- `BankSystem`: stores accounts in an `ArrayList` (Java Collections Framework); linear search and selection sort
- `Account`: account details, deposit and withdraw
- `Activity`: one transaction (type, amount, date)
- `ActivityHistory`: own data structure, a fixed-size circular buffer that keeps only the last 4 activities
- `FileStorage`: saves and loads accounts to a text file
