# DCIT 201 Assignment 1 – Object-Oriented Programming Principles in Java

**Name:** Kingsley Edudzi Gbeve  
**Student ID:** 22454428  
**Public repository:** https://github.com/King22454428/dcit201-assignment1-java-22454428

This repository contains four independent Java questions covering encapsulation, inheritance, polymorphism and abstraction. Each question is kept in its own folder and can be compiled and run separately. No package statements are used.

## Requirements

Use JDK 16 or later (the `instanceof` pattern matching in Question 3 requires Java 16 or later). Open a terminal in the relevant question folder and run the commands shown below.

## Question 1 – Encapsulation: Mobile Money Wallet

**Folder:** `q1-encapsulation`

### Files
- `MoMoWallet.java` – stores wallet information privately and controls deposits, withdrawals, transfers and PIN changes.
- `WalletTest.java` – tests successful and unsuccessful wallet operations.

### How to run
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Test output
```text
Q1: MOBILE MONEY WALLET TEST
Valid deposit of GHS 6000: true
Invalid deposit of GHS 0: false
Withdrawal with wrong PIN: false
Successful withdrawal of GHS 500: true
Transfer of GHS 700 to Kojo: true
Transfer to null wallet: false
Transfer to same wallet: false
Withdrawal larger than balance: false
Withdrawal that exceeds daily limit: false
PIN change: true
Old PIN rejected after change: false
New PIN accepted: true
Invalid phone number caught: Phone number must be 10 digits and start with 0.

Wallets at the end:
Ama Mensah (024****567): GHS 4700.00
Kojo Asare (055****543): GHS 700.00
Ama's transaction count: 4
Kojo's transaction count: 1
```

### In your README
The class has no `setBalance()` because the balance must only change through methods that check the wallet rules. A public setter would allow someone to set an arbitrary balance, including a negative amount, without making a deposit or recording a transaction. The class has no `getPin()` because the PIN is confidential authentication information and should not be exposed to other classes. If `balance` were public, any code could change it directly, bypass the PIN check, the available-balance check, the daily withdrawal limit and the transaction count. The wallet uses its own `withdraw()` and the receiver's `deposit()` during a transfer. The sender records one outgoing transaction and the receiver records one incoming transaction.

## Question 2 – Inheritance: Transport Fares

**Folder:** `q2-inheritance`

### Files
- `Vehicle.java` – parent class containing shared registration, capacity and base-fare information.
- `Trotro.java`, `Taxi.java`, `IntercityBus.java` and `VipBus.java` – the vehicle subclasses.
- `VehicleTest.java` – stores one of each vehicle type in a `Vehicle[]` array and calculates a 20 km fare.

### How to run
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Test output
```text
Q2: TRANSPORT FARES TEST (20 km)
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Adenta
20 km fare: GHS 21.00

Reg: GR-5678-25 | Capacity: 4 | A/C: Yes
20 km fare: GHS 48.00

Reg: AS-4321-25 | Capacity: 50 | Company: STC
20 km fare: GHS 55.00

Reg: VIP-1001-26 | Capacity: 32 | Company: OA Travel | Wi-Fi: Yes
20 km fare: GHS 105.00
```

### Class hierarchy
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### In your README – attempting to override `getRegistrationNumber()`
The following method was added temporarily inside the `Taxi` class:

```java
@Override
public String getRegistrationNumber() {
    return "GR-9999-99";
}
```

The compiler rejected it because `Vehicle.getRegistrationNumber()` is declared `final`. The compiler output was:

```text
/mnt/data/dcit201-assignment1-java-22454428/_attempt_q2/Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

A `final` method cannot be overridden in a subclass. This protects the registration-number accessor from being changed by child classes.

## Question 3 – Polymorphism: Staff Payroll

**Folder:** `q3-polymorphism`

### Files
- `Employee.java` – the parent employee class.
- `HourlyEmployee.java`, `CommissionEmployee.java` and `Intern.java` – employee types with their own pay or role behaviour.
- `Payroll.java` – payroll, bonus and employee-description methods.
- `PayrollTest.java` – tests all employee types through one `Employee[]` array.

### How to run
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Test output
```text
Q3: STAFF PAYROLL TEST
Staff ID: STF001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3500.00
Staff ID: STF002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4375.00
Staff ID: STF003 | Name: Esi Boateng | Role: Commission | Pay: GHS 3100.00
Staff ID: STF004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 12175.00
Default bonus (10%) for Esi: GHS 310.00
Custom bonus (15%) for Esi: GHS 465.00

Employee descriptions:
Ama Mensah receives a fixed monthly salary.
Kojo Asare worked 170.0 hours.
Esi Boateng recorded sales of GHS 12000.00.
Yaw Owusu receives a fixed stipend of GHS 1200.00.
```

### In your README
Compile-time polymorphism is shown by the two overloaded `calculateBonus()` methods. The compiler selects the method based on whether it receives one argument or two arguments. Run-time polymorphism is shown when `Employee` references call overridden methods such as `calculatePay()` and `getRole()`. Although the array type is `Employee[]`, each element refers to an actual object such as `HourlyEmployee`, `CommissionEmployee` or `Intern`. Java uses the object's actual class to choose the overridden method, so each employee displays the correct role and pay. `Payroll.describe()` also uses pattern matching with `instanceof` to access subclass-specific information.

## Question 4 – Abstraction: Student Notification Service

**Folder:** `q4-abstraction`

### Files
- `Notification.java` – abstract parent class with shared recipient and message data and the final `send()` method.
- `Schedulable.java` – interface describing the scheduling capability.
- `SmsNotification.java`, `EmailNotification.java` and `PushNotification.java` – notification channels.
- `NotificationService.java` – stores, sends and schedules notifications.
- `NotificationTest.java` – tests valid and invalid recipients, including an SMS longer than 160 characters.

### How to run
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Test output
```text
Q4: STUDENT NOTIFICATION SERVICE TEST
SMS to 0241234567: "Your registration has been rec..." | Cost: GHS 0.05
Email to ama.mensah@example.com: "Your course registration detai..." | Cost: GHS 0.00
Push notification to tok_ABC12345678: "A new notice has been posted b..." | Cost: GHS 0.00
FAILED: invalid recipient for Email (invalid-email).
SMS to 0559876543: "The faculty office will hold a..." | Cost: GHS 0.10
Total cost of valid notifications: GHS 0.15

Scheduled notifications:
SMS to 0241234567 scheduled for 2026-12-21 09:00.
Email to ama.mensah@example.com scheduled for 2026-12-21 09:00.
SMS to 0559876543 scheduled for 2026-12-21 09:00.
```

### In your README – trying to instantiate `Notification`
The following statement was tested:

```java
Notification notice = new Notification("0241234567", "Hello");
```

The compiler rejected it with:

```text
/mnt/data/dcit201-assignment1-java-22454428/q4-abstraction/NotificationInstantiationAttempt.java:8: error: Notification is abstract; cannot be instantiated
        Notification notice = new Notification("0241234567", "Hello");
                              ^
1 error
```

`Notification` is an abstract class because it contains shared state (recipient and message), shared getters and the common `send()` process, while leaving channel-specific behaviour to subclasses. It cannot be instantiated directly because its abstract methods have no general implementation. `Schedulable` is an interface because it describes a capability that different notification classes can provide. SMS and email notifications implement scheduling, while push notifications do not.

## AI tool use

I used ChatGPT as an AI support tool to help interpret the assignment requirements, explain Java concepts, draft and review code, and check compiler/test output. I reviewed the code and ran the four test programs. I will make sure I can explain the code and the decisions in each question.

## Repository contents

```text
.
├── .gitignore
├── README.md
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
└── q4-abstraction/
```
