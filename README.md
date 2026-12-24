# DCIT 201 · Assignment 1

Object-oriented programming principles in Java  
University of Ghana · Department of Computer Science

**Name** Mershack Ababio Eyiram
**Student ID** 22451353
**Public repository** https://github.com/ababiomersharck-droid/dcit201-assignment1-java-22451353

## Running the programs

Use a Java Development Kit (JDK) 17 or newer. In a terminal, start in the repository's top-level folder. Run each block separately.

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
cd ..
```

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
cd ..
```

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
cd ..
```

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
cd ..
```

Each folder compiles independently. The programs use the default package. The .gitignore file keeps generated .class files out of Git.

## Q1 · Encapsulation

The wallet keeps its balance and PIN private. There is no setBalance() because an unrestricted setter could create money, erase funds or bypass the withdrawal limit. Deposits, withdrawals and transfers change the balance through the wallet's rules. There is no getPin() because callers do not need to see the PIN to request a withdrawal or a PIN change. Exposing it would let other code read and potentially misuse it.

A transfer calls withdraw() on the sender and deposit() on the receiver. Each affected wallet records one transaction for that transfer. Withdrawals and transfers share the daily limit. The wallet uses the local calendar date to reset the daily amount when a withdrawal is made on a new day.

### WalletTest output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Valid withdrawal: true
Transfer: true
Over balance: false
Over daily limit: false
Wrong old PIN: false
Invalid new PIN: false
PIN change: true
Old PIN after change: false
Null transfer: false
Self transfer: false
Negative withdrawal: false
Invalid phone caught: Phone must be 10 digits starting with 0.
Invalid PIN caught: PIN must be exactly 4 digits.
Ama Mensah (024****567): GHS 5500.00
Kojo Owusu (020****543): GHS 500.00
Transaction counts: 3, 1
```

## Q2 · Inheritance

The class hierarchy is

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Vehicle holds the common registration, capacity and base fare. Trotro, Taxi and VipBus provide their own fare calculations. IntercityBus inherits the standard calculation. Calling calculateFare() through a Vehicle reference still runs the implementation for the actual object.

### VehicleTest output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon | 20 km fare: GHS 19.00
Reg: GT-4567-23 | Capacity: 4 | A/C: Yes | 20 km fare: GHS 48.00
Reg: GS-2468-24 | Capacity: 50 | Company: Coastal Transit | 20 km fare: GHS 50.00
Reg: GE-1357-24 | Capacity: 30 | Company: Coastal Transit | Wi-Fi: Yes | 20 km fare: GHS 90.00
Taxi without A/C: GHS 40.00
```

### Attempt to override the final getter

I temporarily added this method to Taxi.java and compiled it with Vehicle.java.

```java
@Override
public String getRegistrationNumber() { return "TEST"; }
```

The compiler reported the following error. The local directory path has been omitted.

```text
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "TEST"; }
                  ^
  overridden method is final
1 error
```

The method in Vehicle is final, so a subclass cannot override it. I removed the attempted override from the working Taxi class.

## Q3 · Polymorphism

The two calculateBonus() methods demonstrate compile-time polymorphism through overloading. The compiler chooses the version with one or two arguments based on the call. The percent argument is a fraction, so 0.05 means 5%.

Runtime polymorphism appears when calculatePay() and getRole() are called on Employee references. Java chooses the overridden method using the actual object's class. The inherited toString() calls those methods, so each employee prints the correct role and pay even when stored in an Employee[] array. The instanceof patterns in describe() also let the method read hours or sales from the appropriate subtype.

### PayrollTest output

```text
E001 | Abena Boateng | Salaried | GHS 3500.00
E002 | Kofi Asare | Hourly | GHS 3500.00
E003 | Efua Addo | Commission | GHS 2600.00
E004 | Yaw Appiah | Intern | GHS 1200.00
Total payroll: GHS 10800.00
Default bonus: GHS 350.00
5% bonus: GHS 175.00
Abena Boateng is on a fixed amount.
Kofi Asare worked 170.0 hours.
Efua Addo sold GHS 12000.00.
Yaw Appiah is on a fixed amount.
160-hour pay: GHS 3200.00
```

## Q4 · Abstraction

Notification holds the recipient and message and supplies the shared send() procedure. Each subclass supplies its channel, recipient validation and cost. The final send() method keeps the common validation and formatting steps in one place.

Schedulable describes a capability that SMS and email support. Push notifications do not implement it. An abstract class can hold shared instance state and implemented methods as well as abstract methods. An interface lets classes promise a common operation without requiring every Notification to support scheduling.

### NotificationTest output

```text
SMS to 0241234567 | Your timetable is ready. | GHS 0.05
Email to student@example.com | Your registration is complete. | GHS 0.00
Push to tok_12345678 | A new notice is available. | GHS 0.00
Failed: invalid recipient for SMS
SMS to 0209876543 | The department meeting is on F... | GHS 0.10
Total cost: GHS 0.15
SMS scheduled for 0241234567 at 2027-01-15 09:00
Email scheduled for student@example.com at 2027-01-15 09:00
SMS scheduled for 0209876543 at 2027-01-15 09:00
```

### Attempt to instantiate the abstract class

I compiled this temporary main program alongside Notification.java.

```java
public class AbstractProbe {
    public static void main(String[] args) {
        Notification notice = new Notification("student", "Hello");
    }
}
```

The compiler reported

```text
AbstractProbe.java:4: error: Notification is abstract; cannot be instantiated
        Notification notice = new Notification("student", "Hello");
                              ^
1 error
```

An abstract class cannot be instantiated directly. Create an SmsNotification, EmailNotification or PushNotification instead. A Notification variable can still refer to any of those objects.

## AI use

I used an AI assistant to help write the Java code, run the tests, capture compiler errors and draft these explanations. I am responsible for reviewing the code and understanding how it works.

