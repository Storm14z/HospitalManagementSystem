# Hospital Management System

Console Java application for **Assignment 2 (Object-Oriented Programming, Astana IT University)** covering inheritance, encapsulation, interface implementation, polymorphism, and object relationships (aggregation, association, and composition).

## Project Structure

```text
HospitalManagementSystem/
├── docs/
│   └── class-diagram.pdf          # UML class diagram (generate or export PNG/PDF)
├── src/
│   ├── Appointment.java
│   ├── AppointmentDetails.java
│   ├── Billable.java
│   ├── Department.java
│   ├── Doctor.java
│   ├── Main.java
│   ├── Patient.java
│   └── Person.java
├── .gitignore
└── README.md
```

## OOP Design & Relationships

- **Inheritance & Polymorphism:** `Person` is the base class with auto-generated `id` (`protected int id`, `idGenerator` starting at `1`) and validation for `name` and `age` (`0-120`). `Patient` and `Doctor` extend `Person` without duplicating inherited fields, override `displayInfo()` and `toString()`, and are stored in a `Person[]` array.
- **Interface & Encapsulation:** `Patient` implements `Billable` (`addCharge`, `payBill`) with no public setter for balance. Invalid values return `false` or fall back to safe defaults while preserving state.
- **Aggregation (`Department` -> `Doctor[]`):** Departments store references to existing `Doctor` instances created outside the department.
- **Association (`Appointment` -> `Patient`, `Doctor`):** Appointments reference existing patients and doctors; updating a doctor's specialization is immediately visible in appointments.
- **Composition (`Appointment` *-- `AppointmentDetails`):** `AppointmentDetails` is `private final` inside `Appointment`, created and owned internally with non-blank validation.

## How to Run

### IntelliJ IDEA
1. Open `HospitalManagementSystem` as a Java project (JDK 17+).
2. Mark `src/` as **Sources Root**.
3. Run `Main.main()`.

### Terminal
```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

## Console Menu

- `1` — Display all patients
- `2` — Display all doctors
- `3` — Display departments and their doctors
- `4` — Display appointments and their details
- `5` — Find a person by ID
- `6` — Add a patient charge
- `7` — Pay a patient bill
- `8` — Update a doctor's specialization
- `0` — Exit

## Test Cases (Step 10)

| # | Scenario | Input | Expected Result | Actual Result |
|---|---|---|---|---|
| 1 | Create patient and doctor objects | 3 patients, 3 doctors | Unique sequential IDs across both subclasses | Verified in console run |
| 2 | Invalid name, age, or salary | Blank name, `age = -5` / `150`, negative salary | Safe constructor defaults or unchanged value | Verified in console run |
| 3 | Charge 2000 to balance 5000 | `addCharge(2000)` | Returns `true`; balance becomes `7000` | Verified in console run |
| 4 | Pay 3000 from balance 7000 | `payBill(3000)` | Returns `true`; balance becomes `4000` | Verified in console run |
| 5 | Pay 5000 from balance 4000 | `payBill(5000)` | Rejected (`false`); balance stays `4000` | Verified in console run |
| 6 | Zero, negative, or nonfinite amount | `0`, `-500`, `NaN`, `Infinity` | Rejected (`false`); balance unchanged | Verified in console run |
| 7 | Update a doctor specialization | Option `8` + new specialization | Appointment reflects updated specialization | Verified in console run |
| 8 | Display department / appointment | Options `3` and `4` | Linked doctors/patients and owned details shown | Verified in console run |
| 9 | Unknown ID or invalid menu input | ID `999`, text `"abc"` | Error message; menu continues without crash | Verified in console run |
| 10 | Select Exit | Option `0` | Application terminates normally | Verified in console run |

## Submission Notes

- Repository: `https://github.com/Storm14z/HospitalManagementSystem`
- Ensure `docs/` contains the UML diagram matching the final code.
