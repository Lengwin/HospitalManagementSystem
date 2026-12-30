import java.util.Scanner;
public class Main{
    private static Scanner scanner= new Scanner(System.in);
    private static Object patients;

    public static void main(String[] args){
        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Aru", 34, "Flu", 4000.0);
        patients[1] = new Patient("Timur", 8, "Cold", 7000.0);
        patients[2] = new Patient();
        patients[2].setName("Dana");
        patients[2].setAge(27);
        patients[2].setDiagnosis("Headache");
        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor("Askar", 45, "Cardiology", 700000.0);
        doctors[1] = new Doctor("Leyla", 51, "Pediatrics", 620000.0);
        doctors[2] = new Doctor();
        doctors[2].setName("Madina");
        doctors[2].setAge(39);
        doctors[2].setSpecialization("Neurology");
        doctors[2].setSalary(650000.0);

        for (Doctor d : doctors) {
            d.displayInfo();
        }
        Department dep1 = new Department(
                "Cardiology", new Doctor[]{doctors[0]}
        );

        Department dep2 = new Department(
                "Other Departments", new Doctor[]{doctors[1], doctors[2]}
        );
        Department[] departments = {dep1, dep2};
        Appointment a1 = new Appointment(
                patients[0], doctors[0], "2026-12-30", "10:00", "Room 101"
        );

        Appointment a2 = new Appointment(
                patients[1], doctors[1], "2026-12-30", "11:00", "Room 102"
        );

        Appointment a3 = new Appointment(
                patients[2], doctors[2], "2026-12-31", "12:00", "Room 103"
        );
        Appointment[] appointments = {a1, a2, a3};
        Person[] people={patients[0],patients[1],patients[2],doctors[0],doctors[1],doctors[2]};
        for(Person person : people){
            person.displayInfo();
        }
        int choice = -1;
        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display patients");
            System.out.println("2. Display doctors");
            System.out.println("3. Display departments");
            System.out.println("4. Display appointments");
            System.out.println("5. Find person by ID");
            System.out.println("6. Add charge to patient");
            System.out.println("7. Pay patient bill");
            System.out.println("8. Update doctor specialization");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.nextLine();
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (choice) {
                    case 1:
                        for (Patient p : patients) {
                            p.displayInfo();
                        }
                        break;
                    case 2:
                        for (Doctor d : doctors) {
                            d.displayInfo();
                        }
                        break;
                    case 3:
                        for (Department d : departments) {
                            d.displayInfo();
                        }
                        break;
                    case 4:
                        for (Appointment a : appointments) {
                            a.displayInfo();
                        }
                        break;
                    case 5:
                        System.out.print("Enter person ID: ");
                        int searchId = Integer.parseInt(scanner.nextLine());
                        boolean found = false;
                        for (Person person : people) {
                            if (person.getId() == searchId) {
                                person.displayInfo();
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Person not found.");
                        }
                        break;
                    case 6:
                        System.out.print("Enter patient ID: ");
                        int chargeId = Integer.parseInt(scanner.nextLine());
                        Patient chargePatient = null;
                        for (Patient p : patients) {
                            if (p.getId() == chargeId) {
                                chargePatient = p;
                                break;
                            }
                        }
                        if (chargePatient == null) {
                            System.out.println("Patient not found.");
                        } else {
                            System.out.print("Enter charge amount: ");
                            double charge = Double.parseDouble(scanner.nextLine());
                            if (chargePatient.addCharge(charge)) {
                                System.out.println("Charge added successfully.");
                            } else {
                                System.out.println("Invalid charge amount.");
                            }
                        }
                        break;
                    case 7:
                        System.out.print("Enter patient ID: ");
                        int paymentId = Integer.parseInt(scanner.nextLine());
                        Patient paymentPatient = null;
                        for (Patient p : patients) {
                            if (p.getId() == paymentId) {
                                paymentPatient = p;
                                break;
                            }
                        }
                        if (paymentPatient == null) {
                            System.out.println("Patient not found.");
                        } else {
                            System.out.print("Enter payment amount: ");
                            double payment = Double.parseDouble(scanner.nextLine());
                            if (paymentPatient.payBill(payment)) {
                                System.out.println("Payment successful.");
                            } else {
                                System.out.println("Invalid payment amount or insufficient balance.");
                            }
                        }
                        break;
                    case 8:
                        System.out.print("Enter doctor ID: ");
                        int doctorId = Integer.parseInt(scanner.nextLine());
                        Doctor selectedDoctor = null;
                        for (Doctor d : doctors) {
                            if (d.getId() == doctorId) {
                                selectedDoctor = d;
                                break;
                            }
                        }
                        if (selectedDoctor == null) {
                            System.out.println("Doctor not found.");
                        } else {
                            System.out.print("Enter new specialization: ");
                            String newSpecialization = scanner.nextLine();
                            selectedDoctor.setSpecialization(newSpecialization);
                            if (selectedDoctor.hasSpecialization(newSpecialization)) {
                                System.out.println("Specialization updated successfully.");
                            } else {
                                System.out.println("Invalid specialization.");
                            }
                        }
                        break;
                    case 0:
                        System.out.println("Exiting the system.");
                        break;
                    default:
                        System.out.println("Invalid menu choice.");
                }
            }
            catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
        } while (choice != 0);
    }
}
