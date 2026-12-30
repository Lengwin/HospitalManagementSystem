# Hospital Management System

## Description
This project is a simple Hospital Management System developed in Java. It demonstrates object-oriented programming concepts, including inheritance, encapsulation, polymorphism, interfaces, and relationships between classes.

## Features
- Manage patient information.
- Manage doctor information.
- Organize doctors into departments.
- Create and display appointments.
- Search for patients and doctors by ID.
- Add charges to patient accounts.
- Process patient bill payments.
- Update doctors' specializations.
- Validate user input and handle invalid data.

## Classes and Structure
- `Person` – Base class containing common person information.
- `Patient` – Represents patients and implements the `Billable` interface.
- `Doctor` – Represents doctors and their specializations.
- `Department` – Stores doctors belonging to a department.
- `Appointment` – Connects a patient and a doctor.
- `AppointmentDetails` – Stores appointment date, time, and room.
- `Billable` – Interface defining billing operations.
- `Main` – Contains sample data and the interactive console menu.

## Technologies
- Java
- IntelliJ IDEA
- Git and GitHub

## How to Run
1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Open `Main.java`.
4. Run the `main()` method.
5. Follow the instructions in the console menu.

## Project Structure
```text
HospitalManagementSystem/
├── src/
├── docs/
├── test-evidence/
├── .gitignore
└── README.md
```

## Testing
Screenshots of the program's test results are available in the `test-evidence` folder.