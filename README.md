# DCIT 201 Assignment 1 — Java

This repository contains the Java solutions for DCIT 201 Assignment 1.

**Student name:** Amoak Aaron  
**Student ID:** 22481937  
**Public repository:** <https://github.com/AaronAmoak/dcit201-assignment1-java-22481937>

## Repository status

The uploaded assignment brief currently ends partway through Question 2. The source-code folders and exact commands for Questions 2–4 will be completed after the full brief is available.

The planned repository layout is:

```text
dcit201-assignment1-java-22481937/
├── README.md
├── question1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
├── question2-inheritance/
├── question3-polymorphism/
└── question4-interfaces/
```

Each question should remain in its own folder. Java source files should not declare a package unless the assignment specifically requires one. Keeping the default package makes the commands below work directly from each question folder.

## Requirements

Install the following before compiling:

- Java Development Kit (JDK) 17 or later
- A terminal or command prompt
- Git, if you want to clone the repository or submit later commits

Check that Java is installed:

```bash
java --version
javac --version
```

Both commands should report a JDK installation. The `javac` command is required for compilation. Installing only the Java Runtime Environment is not enough.

## Get the repository

Clone the public repository with Git:

```bash
git clone https://github.com/AaronAmoak/dcit201-assignment1-java-22481937.git
cd dcit201-assignment1-java-22481937
```

You can also download the repository as a ZIP file from GitHub by selecting **Code**, then **Download ZIP**. Extract the ZIP and open a terminal in the extracted folder.

## Compile and run Question 1

Question 1 uses the `MoMoWallet` class and the `WalletTest` driver program. From the repository root, run:

```bash
cd question1-encapsulation
mkdir -p out
javac -d out MoMoWallet.java WalletTest.java
java -cp out WalletTest
```

The `javac` command compiles both source files and writes the generated `.class` files into the `out` directory. The `java` command runs the class that contains the `public static void main(String[] args)` method.

On Windows PowerShell, use the same commands. If the shell does not support `mkdir -p`, create the output folder manually:

```powershell
New-Item -ItemType Directory -Force out
javac -d out MoMoWallet.java WalletTest.java
java -cp out WalletTest
```

Question 1 should demonstrate the following cases:

- A valid deposit
- An invalid deposit
- A withdrawal with an incorrect PIN
- A successful withdrawal
- A transfer between two wallets
- A withdrawal that is larger than the balance
- A withdrawal that exceeds the daily limit
- A successful PIN change
- An invalid phone number rejected by the constructor
- The final state of both wallets

### Expected Question 1 output

Paste the actual output produced by `WalletTest` below after the implementation is complete. The values must match the program's real output.

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdrawal larger than balance: false
Top-up before daily-limit test: true
Daily-limit withdrawal: true
Daily limit exceeded: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 1200.00
Kojo Addo (055****543): GHS 300.00
```

### Question 1 README answer

The wallet must not provide `setBalance()` because callers could change the balance without satisfying the deposit, withdrawal, transfer, or daily-limit rules. The wallet must not provide `getPin()` because returning the PIN would expose authentication information to outside code. If `balance` were public, any class could assign a negative balance, create money without a valid deposit, bypass the daily withdrawal limit, or overwrite a legitimate balance. Private fields and controlled methods keep the class responsible for enforcing its own rules.

## Compile and run the remaining questions

The exact class names for Questions 2–4 depend on the complete assignment brief. After their source files are added, compile each question from its own folder and place generated files in a temporary `out` directory:

```bash
cd question2-inheritance
mkdir -p out
javac -d out *.java
java -cp out MainClassName
```

Replace `MainClassName` with the class containing the `main` method for Question 2. Repeat the same pattern for Questions 3 and 4:

```bash
cd ../question3-polymorphism
mkdir -p out
javac -d out *.java
java -cp out MainClassName

cd ../question4-interfaces
mkdir -p out
javac -d out *.java
java -cp out MainClassName
```

On Windows PowerShell, create each output directory with `New-Item -ItemType Directory -Force out`, then use the same `javac` and `java` commands.

If a question uses packages, compile from the repository root with the package-aware source paths instead. The final commands will be updated once the complete brief and source files are available.

## Clean generated files

Compiled `.class` files are generated artifacts and should not be committed. Remove the temporary output directories when you want a clean working tree:

```bash
find . -type d -name out -prune -exec rm -rf {} +
```

On Windows PowerShell:

```powershell
Get-ChildItem -Directory -Recurse -Filter out | Remove-Item -Recurse -Force
```

A `.gitignore` file should also exclude Java build output:

```gitignore
out/
*.class
```

## Common errors

### `javac: command not found`

Install a JDK and ensure its `bin` directory is on your system `PATH`. Confirm the fix with `javac --version`.

### `Could not find or load main class`

Run the command from the question folder, use the output directory in the classpath, and provide the class name without `.java` or `.class`:

```bash
java -cp out WalletTest
```

The class name must match the class that contains the `main` method, including capitalization.

### `file not found: *.java`

Check that you are inside the correct question folder and that the Java source files have been added. Run `ls` on macOS/Linux or `Get-ChildItem` on PowerShell.

### Compilation errors

Read the first compiler error before the later errors. Confirm that file names match public class names exactly, braces are balanced, and every referenced class is included in the `javac` command.

## Commit and push changes

Use a separate commit for each meaningful question or documentation change:

```bash
git status
git add README.md
git commit -m "docs: explain Java compilation and execution"
git push origin main
```

Suggested commit messages include:

```text
Q1: add wallet implementation
Q1: add wallet tests
Q2: add vehicle inheritance classes
Q3: add polymorphism demonstration
Q4: add interface implementation
```

The assignment requires at least five commits. Commit the work as it is completed instead of combining every change into one final commit.

## Final submission checklist

Before submitting, confirm that:

- The repository is public.
- `README.md` is at the repository top level.
- Your full name and student ID are present.
- Each question has its own folder.
- Every question compiles from a clean checkout.
- The README contains the real output for every question.
- The README answers the required “In your README” section for every question.
- The README accurately states whether AI tools were used and how.
- There are at least five clear commits.
- Generated `.class` files and `out` directories are not committed.
- The downloaded ZIP contains `README.md` and all four question folders.

## AI-tool statement

AI assistance was used to create the initial repository README and explain Java compilation and execution commands. The Java source code and final assignment answers should be reviewed and verified by the student before submission. Update this statement if additional AI assistance is used.
