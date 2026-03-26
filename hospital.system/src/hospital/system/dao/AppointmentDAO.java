package hospital.system.dao;

import hospital.system.model.Appointment;
import hospital.system.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    // Add Appointment
    public void addAppointment(Appointment appointment) {
        String sql = "INSERT INTO appointments (patient_id, doctor_name, date, time, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, appointment.getPatientId());
            stmt.setString(2, appointment.getDoctorName());
            stmt.setDate(3, appointment.getDate());
            stmt.setTime(4, appointment.getTime());
            stmt.setString(5, appointment.getStatus());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) appointment.setId(rs.getInt(1));

            System.out.println("Appointment scheduled successfully for Patient ID: " + appointment.getPatientId());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all appointments
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Appointment a = new Appointment();
                a.setId(rs.getInt("id"));
                a.setPatientId(rs.getInt("patient_id"));
                a.setDoctorName(rs.getString("doctor_name"));
                a.setDate(rs.getDate("date"));
                a.setTime(rs.getTime("time"));
                a.setStatus(rs.getString("status"));
                appointments.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }

    // Update appointment
    public void updateAppointment(Appointment appointment) {
        String sql = "UPDATE appointments SET patient_id=?, doctor_name=?, date=?, time=?, status=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, appointment.getPatientId());
            stmt.setString(2, appointment.getDoctorName());
            stmt.setDate(3, appointment.getDate());
            stmt.setTime(4, appointment.getTime());
            stmt.setString(5, appointment.getStatus());
            stmt.setInt(6, appointment.getId());
            stmt.executeUpdate();

            System.out.println("Appointment updated successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete appointment
    public void deleteAppointment(int id) {
        String sql = "DELETE FROM appointments WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Appointment deleted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}