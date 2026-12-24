# Lab preparation and submission guide

## 1. Get the project running

1. Extract the ZIP to a folder you can find, such as Documents. If you intend to publish the existing Git history, use the complete project folder supplied separately in the workspace, or clone the supplied Git bundle as explained in section 5.
2. Install a JDK version 17 or newer if Java is not already installed. Open PowerShell and run the commands below. Both should display a version number.

```powershell
java -version
javac -version
```

3. Open the project folder in VS Code or your preferred editor. Open a terminal in the folder containing README.md.
4. Run the four command blocks in README.md. Each block enters a question folder, compiles its Java files, runs its test class and returns to the root folder. Compare your output with the README.
5. If you see a compilation error, check that you are inside the correct question folder and that the filename matches the public class name. Run javac -version to check the JDK version.

## 2. Read and explain the code

### Common Java notation

- A class defines a kind of object. A constructor has the class name and runs when new creates an object.
- private limits direct access to the declaring class. public makes a member accessible to callers. protected also permits access from subclasses.
- final on a field prevents reassignment after initialization. On a method it prevents overriding. static members belong to the class.
- this refers to the current object. super calls a parent constructor or method. @Override asks the compiler to check that a method overrides an inherited one.
- A boolean method returns true or false. An if statement can return early when a rule fails. A for-each loop visits each item in an array or list.
- String.format and printf use format markers. %s prints a string, %d an integer, and %.2f a number with two decimal places.

### Q1 — MoMoWallet and WalletTest

- The fields hold the owner's details, PIN, balance, daily withdrawals and transaction count. The phone number is final. DAILY_LIMIT is shared by all wallets.
- The constructor checks the phone with a regular expression. The pattern 0[0-9]{9} means a zero followed by nine digits. validPin checks for exactly four digits. An invalid constructor argument causes an exception.
- canDeposit checks for a positive, finite amount and a finite resulting balance. deposit adds the amount and increments the count only when the check passes.
- withdraw checks the PIN, amount, available balance and daily limit. LocalDate records the day of the last successful withdrawal. On a new day the amount used for the limit starts at zero.
- transfer first rejects an invalid destination or an amount the receiver cannot accept. It then calls withdraw and deposit. The sender's withdrawal includes the transfer in the daily limit.
- changePin checks the old PIN and validates the new one. The getters expose only the requested values. getMaskedPhone keeps the first and last three digits. toString formats the balance to two decimal places.
- WalletTest creates two wallets. Follow the balance from 7000 to 6000 to 5500. The 4000 withdrawal would bring the day's withdrawals to 5500, so it fails. The try/catch blocks show invalid constructor arguments.

### Q2 — Vehicle and its subclasses

- Vehicle stores the registration, capacity and base fare. calculateFare adds the base fare to the per-kilometre rate multiplied by distance.
- Trotro supplies a route and uses 0.80 per kilometre. Taxi passes capacity 4 to super and multiplies the parent fare by 1.20 when A/C is present.
- IntercityBus adds a company and inherits the standard fare. VipBus extends IntercityBus and multiplies that fare by 1.5. Each details override starts with super.getDetails() to retain the parent information.
- VehicleTest stores different objects in a Vehicle array. The loop calls the appropriate fare implementation for each actual object.
- Try explaining why the registration getter cannot be overridden. The final modifier on the parent method makes the compiler reject the attempted override shown in README.

### Q3 — Employee and Payroll

- Employee holds the common name, ID and salary. Its calculatePay returns the salary, and getRole returns Salaried.
- HourlyEmployee uses Math.min to cap regular hours at 160 and Math.max to find overtime hours above 160. Overtime is paid at 1.5 times the hourly rate.
- CommissionEmployee adds sales multiplied by the commission rate to the base salary. Intern passes 1200 to the parent constructor and overrides only getRole.
- Employee.toString calls getRole and calculatePay. Java selects the override belonging to the actual object, including when the reference has type Employee.
- Payroll.totalPayroll adds each employee's pay. The two calculateBonus methods have different parameter lists. The one-argument version calls the two-argument version with 0.10.
- describe uses instanceof pattern matching to check the subtype and obtain a variable of that type. PayrollTest shows each role, the total, both bonuses and the 160-hour boundary.

### Q4 — Notification and Schedulable

- Notification holds the recipient and message. Its abstract methods require subclasses to supply the channel, validation and cost.
- send is final and uses those methods. It returns a failure for an invalid recipient. Otherwise it shows the channel, recipient, message preview and cost. A message longer than 30 characters gets an ellipsis.
- SmsNotification checks the ten-digit phone format. Math.ceil rounds the message length up to the next 160-character segment before multiplying by 0.05.
- EmailNotification checks for an @ and a later dot. PushNotification checks the tok_ prefix and minimum length. Both are free.
- Schedulable declares schedule. SMS and email implement it. PushNotification does not, so scheduleAll skips it. The scheduling methods produce a description for this assignment; they do not connect to a real delivery service.
- NotificationService stores notifications in a List. sendAll prints every result and adds only valid costs. NotificationTest includes an invalid phone and a long SMS.
- The temporary compiler example in README shows why new Notification(...) fails. A concrete subclass supplies the missing implementations.

## 3. Add your details

Open the project in your editor. Replace every occurrence of [FULL NAME] and [STUDENT ID] with your own details, including the comments at the top of every Java file. Replace [REPOSITORY URL] in README with the public GitHub URL. Search the whole project for the placeholders again before committing. Review the AI statement so it accurately describes your use.

## 4. Create and publish the repository

1. Sign in to GitHub. Create a new repository named dcit201-assignment1-java- followed by your student ID. Choose Public. Leave the option to initialize with a README unchecked because this project already has one.
2. Open PowerShell in the complete local repository folder. Run git status and git log --oneline to confirm the files and commits are present. If you only extracted the submission ZIP, use section 5 to recover the commit history first.
3. Before publishing, review the commit author details with git log --format="%h %an <%ae>". GitHub may display the author email from these commits publicly. If you need to change it, use your GitHub-provided no-reply address and update the existing commits before pushing. See GitHub documentation on changing author information for the steps.

After updating your details, run the commands below. Replace the example URL with the URL of your newly created repository.

```powershell
git add .
git commit -m "Add student details and repository link"
git remote add origin https://github.com/YOUR-USERNAME/dcit201-assignment1-java-YOUR-ID.git
git push -u origin HEAD
```

If origin already exists, inspect it with git remote -v. If it points to the wrong location, use git remote set-url origin followed by your repository URL. Complete GitHub's sign-in prompt if one appears. Do not share passwords or tokens.

4. Open the repository URL in a private browser window while signed out. Check that the README and all four folders are visible. Check the commit history for at least five commits.
5. On the repository page select Code, then Download ZIP. Open the downloaded ZIP and check that README.md and all four question folders are present.
6. Sign in to Sakai, open the DCIT 201 assignment, attach that ZIP and submit before the deadline. Check the confirmation or submission status.

## 5. Recover the local Git history if needed

A GitHub-style source ZIP has no .git history. If you have the supplied dcit201-history.bundle file, open PowerShell in the folder containing it and run

```powershell
git clone .\dcit201-history.bundle dcit201-assignment
cd dcit201-assignment
git remote remove origin
```

This creates a working repository with the existing commits. Continue with sections 3 and 4 inside this new folder. The bundle contains the project history, so changes made later in another folder are not included automatically.

## Reference

GitHub's instructions for importing local code and downloading a ZIP are available at
https://docs.github.com/en/migrations/importing-source-code/using-the-command-line-to-import-source-code/adding-locally-hosted-code-to-github
and
https://docs.github.com/en/repositories/working-with-files/using-files/downloading-files-from-github


