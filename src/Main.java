import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 3 пациента
        Patient p1 = new Patient("Alibek", 24, 15000.0);
        Patient p2 = new Patient("Dana", 31, 0.0);
        Patient p3 = new Patient("Timur", 19, 8500.0);
        Patient[] patients = {p1, p2, p3};

        // 3 врача
        Doctor d1 = new Doctor("Dr. Smirnov", 45, "Cardiology");
        Doctor d2 = new Doctor("Dr. Ivanova", 38, "Neurology");
        Doctor d3 = new Doctor("Dr. Karimov", 50, "Therapy");
        Doctor[] doctors = {d1, d2, d3};

        // Полиморфизм: Person[]
        Person[] people = {p1, p2, p3, d1, d2, d3};

        // 2 департамента (агрегация)
        Department cardio = new Department("Cardiology Wing", 5);
        cardio.addDoctor(d1);
        cardio.addDoctor(d3);

        Department neuro = new Department("Neurology Wing", 5);
        neuro.addDoctor(d2);
        Department[] departments = {cardio, neuro};

        // 3 приёма (ассоциация + композиция)
        Appointment a1 = new Appointment(p1, d1, "2026-12-30", "10:00", "204");
        Appointment a2 = new Appointment(p2, d2, "2026-12-30", "11:30", "305");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "09:15", "102");
        Appointment[] appointments = {a1, a2, a3};

        int choice;
        do {
            printMenu();
            choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> showAllPeople(people);
                case 2 -> showDepartments(departments);
                case 3 -> showAppointments(appointments);
                case 4 -> findPersonById(people);
                case 5 -> chargePatient(patients);
                case 6 -> payPatientBill(patients);
                case 7 -> changeDoctorSpecialization(doctors, appointments);
                case 8 -> runValidationDemo(p1, d1, a1);
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option. Try 0-8.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Hospital Management System ===");
        System.out.println("1. View all people (polymorphism)");
        System.out.println("2. View departments");
        System.out.println("3. View appointments");
        System.out.println("4. Find person by ID");
        System.out.println("5. Add charge to patient");
        System.out.println("6. Pay patient bill");
        System.out.println("7. Change doctor specialization (check appointment sync)");
        System.out.println("8. Run quick validation demo");
        System.out.println("0. Exit");
    }

    private static void showAllPeople(Person[] people) {
        for (Person person : people) {
            person.displayInfo();
        }
    }

    private static void showDepartments(Department[] departments) {
        for (Department dept : departments) {
            dept.displayInfo();
        }
    }

    private static void showAppointments(Appointment[] appointments) {
        for (Appointment app : appointments) {
            app.displayInfo();
        }
    }

    private static void findPersonById(Person[] people) {
        int id = readInt("Enter ID: ");
        for (Person p : people) {
            if (p.getId() == id) {
                p.displayInfo();
                return;
            }
        }
        System.out.println("Person with ID " + id + " not found.");
    }

    private static void chargePatient(Patient[] patients) {
        Patient p = findPatientById(patients, readInt("Enter Patient ID: "));
        if (p == null) return;
        double amount = readDouble("Enter charge amount: ");
        if (p.addCharge(amount)) {
            System.out.println("Charge added. New balance: " + p.getBalance());
        } else {
            System.out.println("Charge rejected (invalid amount).");
        }
    }

    private static void payPatientBill(Patient[] patients) {
        Patient p = findPatientById(patients, readInt("Enter Patient ID: "));
        if (p == null) return;
        double amount = readDouble("Enter payment amount: ");
        if (p.payBill(amount)) {
            System.out.println("Payment accepted. Remaining balance: " + p.getBalance());
        } else {
            System.out.println("Payment rejected (invalid amount or exceeds balance).");
        }
    }

    private static void changeDoctorSpecialization(Doctor[] doctors, Appointment[] appointments) {
        int id = readInt("Enter Doctor ID: ");
        Doctor target = null;
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                target = d;
                break;
            }
        }
        if (target == null) {
            System.out.println("Doctor not found.");
            return;
        }
        System.out.print("Enter new specialization: ");
        String newSpec = scanner.nextLine();
        if (target.setSpecialization(newSpec)) {
            System.out.println("Updated: " + target);
            System.out.println("Appointments after update:");
            for (Appointment app : appointments) {
                if (app.getDoctor() == target) {
                    app.displayInfo();
                }
            }
        } else {
            System.out.println("Invalid specialization. Kept previous value.");
        }
    }

    private static void runValidationDemo(Patient p, Doctor d, Appointment a) {
        System.out.println("Negative charge allowed? " + p.addCharge(-500));
        System.out.println("Overpay allowed? " + p.payBill(p.getBalance() + 100));
        System.out.println("Invalid age (-5) allowed? " + d.setAge(-5));
        System.out.println("Empty room allowed? " + a.getDetails().setRoom("  "));
        System.out.println("Current state: " + p + " | " + d + " | " + a);
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        System.out.println("Patient not found.");
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}