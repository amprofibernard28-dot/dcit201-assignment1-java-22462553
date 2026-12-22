# DCIT201 Assignment 1: OOP Principles in Java

**Name:** Bernard Amprofi
**Student ID:** 22462553
**Repository:** https://github.com/YOUR-USERNAME/dcit201-assignment1-java-22462553

## Question 1: Encapsulation

Run:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to self: false
Transfer to null: false
Kofi withdraws 2000 (balance too low): false
Ama withdraws 4000 (over daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 5678: true
Withdraw with old PIN: false
Withdraw with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama transactions: 4
Kofi transactions: 1
Ama Mensah (024****567): GHS 6490.00
Kofi Boateng (020****654): GHS 1000.00
```

**Why there is no setBalance() or getPin():** The balance should change only through deposit, withdraw and transfer, which check the rules and count transactions. A setBalance() would let any code skip those checks. A getPin() would let any code read the PIN and then use it to withdraw money. If balance were public, code could write `wallet.balance = 1000000;` or make it negative, ignoring the PIN, the daily limit and the transaction count.

## Question 2: Inheritance

Run:

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Vehicle: Reg: GR-1234-24 | Capacity: 15
  Fare for 20 km: GHS 35.00
Trotro: Reg: GT-2211-23 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 19.00
Taxi: Reg: GW-4455-22 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00
Taxi: Reg: GE-7788-21 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 40.00
IntercityBus: Reg: AS-9090-24 | Capacity: 45 | Company: STC
  Fare for 20 km: GHS 50.00
VipBus: Reg: GN-1001-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00
```

**Class hierarchy:**

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Overriding getRegistrationNumber() in Taxi** (tried, then removed):

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in Vehicle, so no subclass may override it. This guarantees that every vehicle reports its registration number the same way.

## Question 3: Polymorphism

Run:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asare | Hourly | GHS 3500.00
C003 | Efua Quaye | Commission | GHS 3000.00
I004 | Kwame Adjei | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Default bonus for Akosua Owusu: GHS 400.00
15% bonus for Akosua Owusu: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Asare worked 170.0 hours
Efua Quaye sold GHS 30000.00
Kwame Adjei is on a fixed amount
```

**Compile-time polymorphism:** the two overloaded `calculateBonus` methods in Payroll. The compiler picks one from the number and types of the arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` are overridden in the subclasses. Java picks the version from the object's actual class while the program runs.

**Why each role is correct in an Employee[]:** The array type only controls which methods I am allowed to call. Each element is still an HourlyEmployee, CommissionEmployee, Intern or Employee object. When `toString()` calls `getRole()`, Java runs the version belonging to that object (dynamic dispatch).

## Question 4: Abstraction

Run:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0244123567: Lab moved to Room 2. (GHS 0.05)
SMS to 0201987654: Reminder: the DCIT201 assignme... (GHS 0.10)
Email to student@st.ug.edu.gh: Your registration has been con... (GHS 0.00)
Push to tok_abc123xyz: New notice posted. (GHS 0.00)
FAILED: invalid Email recipient: wrong.address@com
Total cost: GHS 0.15
SMS to 0244123567 scheduled for 2027-01-11 09:00
SMS to 0201987654 scheduled for 2027-01-11 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 09:00
```

**Trying `new Notification(...)`** (tried, then removed):

```
Try.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

Notification is abstract. It has methods with no body (getChannel, isValidRecipient, getCost), so an object of it would be incomplete. Only a concrete subclass can be created.

**Why an abstract class and an interface:** All notifications share fields (recipient, message) and code (the constructor, getters and send()), so an abstract class holds them. Schedulable is only an ability that some channels have (SMS and email, not push). An interface expresses that without forcing it on every notification, and a class can implement it while already extending Notification.

## Use of AI

I used an AI tool (Claude by Anthropic). It wrote the Java code, the test programs and the draft of this README, including the written answers.
