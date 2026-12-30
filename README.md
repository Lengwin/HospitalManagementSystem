Hospital Management System

Description

This project is a simple Hospital Management System developed in Java. It demonstrates object-oriented programming concepts, including inheritance, encapsulation, polymorphism, interfaces, and relationships between classes.

Features

Manage patient information.

Manage doctor information.

Organize doctors into departments.

Create and display appointments.

Search for patients and doctors by ID.

Add charges to patient accounts.

Process patient bill payments.

Update doctors' specializations.

Validate user input and handle invalid data.

Classes and Structure

Person – Base class containing common person information.

Patient – Represents patients and implements the Billable interface.

Doctor – Represents doctors and their specializations.

Department – Stores doctors belonging to a department.

Appointment – Connects a patient and a doctor.

AppointmentDetails – Stores appointment date, time, and room.

Billable – Interface defining billing operations.

Main – Contains sample data and the interactive console menu.

Technologies

Java

IntelliJ IDEA

Git and GitHub

How to Run

Clone or download this repository.

Open the project in IntelliJ IDEA.

Open Main.java.

Run the main() method.

Follow the instructions in the console menu.

Project Structure

HospitalManagementSystem/
├── src/
│   ├── Main.java
│   ├── Person.java
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Department.java
│   ├── Appointment.java
│   ├── AppointmentDetails.java
│   └── Billable.java
├── docs/
│   └── HospitalManagementSystem.png
├── test-evidence/
├── .gitignore
└── README.md

Testing

Screenshots of the program's test results are available in the test-evidence folder.
