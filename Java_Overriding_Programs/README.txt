JAVA METHOD OVERRIDING - PROGRAMS

This folder contains five standalone Java programs based on the uploaded
Overriding.docx assignment.

FILES
1. Q1_EmployeeSalary.java
   Employee salary calculation and protected method overriding.

2. Q2_BankWithdrawal.java
   Bank account withdrawal rules and overriding-rule examples.

3. Q3_ExaminationResults.java
   Runtime polymorphism, static method hiding, and overloading.

4. Q4_NotificationSystem.java
   Notification runtime dispatch, overloading, and @Override.

5. Q5_VehiclePolymorphism.java
   Vehicle polymorphism, access modifiers, and final methods.

HOW TO RUN
1. Install a JDK.
2. Open Command Prompt / Terminal in this folder.
3. Compile one program:
   javac Q1_EmployeeSalary.java
4. Run it:
   java Q1_EmployeeSalary

Repeat with Q2_BankWithdrawal, Q3_ExaminationResults,
Q4_NotificationSystem, and Q5_VehiclePolymorphism.

IMPORTANT JAVA OVERRIDING RULES
- An overriding method cannot reduce visibility.
- It may keep the same visibility or increase it.
- The parameter list must match to override.
- A return type must be the same or covariant (for reference types).
- A checked exception in the overriding method cannot be broader
  than the checked exception allowed by the parent method.
- Static methods are hidden, not overridden.
- Final methods cannot be overridden.
- Constructors cannot be overridden.
- @Override asks the compiler to verify that the method really overrides.

The programs use console output to simulate the required behaviours.
The sample mileage figures are illustrative.
