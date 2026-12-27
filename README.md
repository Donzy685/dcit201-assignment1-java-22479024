# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Matthew Bondzie
**Student ID:** 22479024
**Repository:** https://github.com/Donzy685/dcit201-assignment1-java-22479024

Needs JDK 17 or newer (Q3 and Q4 use pattern matching with `instanceof`). There are no package statements, and each question compiles and runs on its own.

## Question 1: Encapsulation (Mobile Money Wallet)

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
[Deposits]
Nii deposits 1800                                          succeeded
Nii deposits 0                                             failed
Nii deposits -75                                           failed
[Withdrawals]
Nii withdraws 100 using PIN 9999                           failed
Nii withdraws 200 using PIN 3141                           succeeded
Nii withdraws 5000 (more than the balance)                 failed
[Transfers]
Nii sends 350 to Selase                                    succeeded
Nii sends 50 to himself                                    failed
Nii sends 50 to null                                       failed
Selase withdraws 900 (she only has 350)                    failed
[Daily limit 5000.0]
Nii has taken out 550 so far and holds GHS 9250.0
Nii withdraws 4500 (would make 5050)                       failed
Nii withdraws 4450 (makes exactly 5000)                    succeeded
Nii withdraws 1 more                                       failed
Nii sends 20 to Selase (transfers count too)               failed
[PIN change]
Change PIN, wrong old PIN                                  failed
Change PIN to 5 digits                                     failed
Change PIN to 6060                                         succeeded
[Invalid wallets]
Caught: Phone number must be 10 digits starting with 0
Caught: Phone number must be 10 digits starting with 0
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
[Final]
Nii Armah (027****122): GHS 4800.00  (transactions: 5)
Selase Dzifa (059****234): GHS 350.00  (transactions: 1)
```

### In your README

**Why there is no `setBalance()`.** If a method could set the balance directly, anybody could give a wallet any amount without paying in, and the checks inside `deposit`, `withdraw` and `transfer` (positive amount, correct PIN, enough money, daily limit) would be pointless. Leaving the setter out means the balance can only move through those checked methods.

**Why there is no `getPin()`.** The PIN is a secret. The wallet only needs to compare a PIN that someone types with the stored one, and it does that inside the class. A getter would let any other code read the secret.

**What could go wrong if `balance` were public.** Any code could run `wallet.balance = 50000;` or even set it to a negative number. No rule would be checked and the transaction count would not change, so the numbers could no longer be trusted. A private field closes that door.

## Question 2: Inheritance (Transport Fares)

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GT-3318-24 | Capacity: 16 | Route: Kasoa - Circle
  20 km fare: GHS 19.00
Reg: GW-6024-23 | Capacity: 4 | A/C: Yes
  20 km fare: GHS 50.40
Reg: AS-1905-22 | Capacity: 48 | Company: Ford Transport
  20 km fare: GHS 85.00
Reg: GN-8801-25 | Capacity: 28 | Company: Greater Accra Express | Wi-Fi: Yes
  20 km fare: GHS 157.50
-- extra checks --
Reg: GW-7000-21 | Capacity: 4 | A/C: No
  20 km fare: GHS 42.00
Registration of the VIP bus: GN-8801-25
Company of the intercity bus: Ford Transport
```

### In your README

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

When I added `getRegistrationNumber()` to `Taxi`, the compiler stopped with:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

In `Vehicle` the method is written as `public final String getRegistrationNumber()`. The word `final` on a method means "this cannot be overridden", so the compiler does not let `Taxi` provide its own version. That way a registration number is read in the same way for every kind of vehicle. I deleted the test method afterwards.

## Question 3: Polymorphism (Staff Payroll)

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
M301 | Akosua Mintah | Salaried | GHS 5500.00
M302 | Ibrahim Yakubu | Hourly | GHS 3471.00
M303 | Delali Kumah | Commission | GHS 3600.00
M304 | Nana Yaa Pokua | Intern | GHS 1200.00

Total payroll: GHS 13771.00
Bonus for Akosua Mintah (default 10%): GHS 550.00
Bonus for Akosua Mintah (8%): GHS 440.00

Akosua Mintah receives a fixed amount
Ibrahim Yakubu put in 172.0 hours
Delali Kumah made sales of GHS 28000.00
Nana Yaa Pokua receives a fixed amount

M305 | Joyce Baah | Hourly | GHS 1560.00
M306 | Samuel Tei | Hourly | GHS 3120.00
```

### In your README

**Compile-time polymorphism.** The two versions of `calculateBonus` in `Payroll` are overloaded: same name, different parameters. The compiler picks one by looking at how many arguments the call has, before the program runs.

**Run-time polymorphism.** `calculatePay()` and `getRole()` are overridden in the subclasses. When `Employee.toString()` or `totalPayroll()` calls them, Java decides which version to run while the program is running, from the real object.

**Why each employee prints its own role even though the array is `Employee[]`.** The array type tells the compiler which methods are allowed, but at run time Java uses the class of the object that is actually stored. So `getRole()` returns "Hourly" for the `HourlyEmployee`, "Commission" for the `CommissionEmployee` and "Intern" for the `Intern`. This is dynamic dispatch.

## Question 4: Abstraction (Student Notification Service)

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
Length of the long SMS: 227
--- sending ---
[SMS] 0555666777 : Your fees receipt is ready. : GHS 0.05
[SMS] 0201112223 : The Bursar's office has extend... : GHS 0.10
[SMS] FAILED - bad recipient: 05556667
[Email] bursar@ug.edu.gh : Fees deadline extended to mont... : GHS 0.00
[Email] FAILED - bad recipient: bursar.ug.edu.gh
[Push] tok_Zx81Qm20LpR7 : Your receipt is ready in the a... : GHS 0.00
[Push] FAILED - bad recipient: tok_123
Total cost: GHS 0.15
--- scheduling ---
SMS for 0555666777 will go out on 2026-12-29 07:45
SMS for 0201112223 will go out on 2026-12-29 07:45
Email for bursar@ug.edu.gh will go out on 2026-12-29 07:45
```

### In your README

I wrote `new Notification("0555666777", "hi")` in `main`, and got:

```
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0555666777", "hi");
                         ^
1 error
```

`Notification` is abstract: three of its methods have no body, so it is unfinished and Java will not make an object from it. Only a complete subclass such as `SmsNotification` can be created.

**Why `Notification` is an abstract class and `Schedulable` is an interface.** All notifications are the same kind of thing and share data (recipient, message) and a method (`send()`), so a parent class is the right place for them. Scheduling is just an extra ability that only some channels have. An interface is meant for an ability like that, and a class can implement it without being tied to a parent. That is why SMS and Email implement `Schedulable` and Push does not.

## Use of AI tools

Yes, I used an AI tool (Claude). It wrote the code, the test programs and the draft of this README. It compiled and ran every question to produce the outputs above, and it explained the code to me afterwards.
