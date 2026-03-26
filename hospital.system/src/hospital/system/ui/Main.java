package hospital.system.ui;

import hospital.system.dao.PatientDAO;
import hospital.system.dao.AppointmentDAO;
import hospital.system.model.Patient;
import hospital.system.model.Appointment;

import java.sql.Date;
import java.sql.Time;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientDAO patientDAO = new PatientDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO();
        int choice;

        do {
            System.out.println("\n--- Hospital Appointment System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Schedule Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Update Appointment");
            System.out.println("8. Delete Appointment");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Patient Name: "); String name = sc.nextLine();
                    System.out.print("Age: "); int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Gender: "); String gender = sc.nextLine();
                    System.out.print("Contact: "); String contact = sc.nextLine();
                    patientDAO.addPatient(new Patient(name, age, gender, contact));
                    break;

                case 2:
                    List<Patient> patients = patientDAO.getAllPatients();
                    System.out.printf("%-5s %-20s %-5s %-10s %-15s\n", "ID", "Name", "Age", "Gender", "Contact");
                    System.out.println("----------------------------------------------------");
                    for (Patient p : patients) {
                        System.out.printf("%-5d %-20s %-5d %-10s %-15s\n", p.getId(), p.getName(), p.getAge(), p.getGender(), p.getContact());
                    }
                    break;

                case 3:
                    System.out.print("Enter Patient ID to update: "); int pid = sc.nextInt(); sc.nextLine();
                    System.out.print("New Name: "); String newName = sc.nextLine();
                    System.out.print("New Age: "); int newAge = sc.nextInt(); sc.nextLine();
                    System.out.print("New Gender: "); String newGender = sc.nextLine();
                    System.out.print("New Contact: "); String newContact = sc.nextLine();
                    Patient updatedPatient = new Patient(newName, newAge, newGender, newContact);
                    updatedPatient.setId(pid);
                    patientDAO.updatePatient(updatedPatient);
                    break;

                case 4:
                    System.out.print("Enter Patient ID to delete: "); int delPid = sc.nextInt();
                    patientDAO.deletePatient(delPid);
                    break;

                case 5:
                    System.out.print("Patient ID: "); int apPtId = sc.nextInt(); sc.nextLine();
                    System.out.print("Doctor Name: "); String docName = sc.nextLine();
                    System.out.print("Date (YYYY-MM-DD): "); Date date = Date.valueOf(sc.nextLine());
                    System.out.print("Time (HH:MM:SS): "); Time time = Time.valueOf(sc.nextLine());
                    System.out.print("Status: "); String status = sc.nextLine();
                    appointmentDAO.addAppointment(new Appointment(apPtId, docName, date, time, status));
                    break;

                case 6:
                    List<Appointment> appointments = appointmentDAO.getAllAppointments();
                    System.out.printf("%-5s %-10s %-20s %-12s %-10s %-10s\n", "ID", "PatientID", "Doctor", "Date", "Time", "Status");
                    System.out.println("---------------------------------------------------------------------");
                    for (Appointment a : appointments) {
                        System.out.printf("%-5d %-10d %-20s %-12s %-10s %-10s\n", a.getId(), a.getPatientId(), a.getDoctorName(), a.getDate(), a.getTime(), a.getStatus());
                    }
                    break;

                case 7:
                    System.out.print("Appointment ID to update: "); int apId = sc.nextInt(); sc.nextLine();
                    System.out.print("Patient ID: "); int upPtId = sc.nextInt(); sc.nextLine();
                    System.out.print("Doctor Name: "); String upDoc = sc.nextLine();
                    System.out.print("Date (YYYY-MM-DD): "); Date upDate = Date.valueOf(sc.nextLine());
                    System.out.print("Time (HH:MM:SS): "); Time upTime = Time.valueOf(sc.nextLine());
                    System.out.print("Status: "); String upStatus = sc.nextLine();
                    Appointment updatedAppointment = new Appointment(upPtId, upDoc, upDate, upTime, upStatus);
                    updatedAppointment.setId(apId);
                    appointmentDAO.updateAppointment(updatedAppointment);
                    break;

                case 8:
                    System.out.print("Appointment ID to delete: "); int delApId = sc.nextInt();
                    appointmentDAO.deleteAppointment(delApId);
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);
    }
}