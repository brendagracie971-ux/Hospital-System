package database;

import model.Appointment;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

	public static boolean bookAppointment(Appointment a) {

	    String check = "SELECT * FROM appointments WHERE doctor_id=? AND appointment_time=?";
	    String insert = "INSERT INTO appointments(patient_id, doctor_id, appointment_time, status) VALUES(?,?,?,?)";

	    try (Connection conn = DBConnection.getConnection()) {

	        PreparedStatement cp = conn.prepareStatement(check);
	        cp.setInt(1, a.getDoctorId());
	        cp.setString(2, a.getAppointmentTime());

	        if (cp.executeQuery().next()) return false;

	        PreparedStatement ps = conn.prepareStatement(insert);
	        ps.setInt(1, a.getPatientId());
	        ps.setInt(2, a.getDoctorId());
	        ps.setString(3, a.getAppointmentTime());
	        ps.setString(4, a.getStatus());

	        ps.executeUpdate();
	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}    
    public static void cancelAppointment(int id) {
        String sql = "DELETE FROM appointments WHERE id=?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Appointment> getAllAppointments() {

        List<Appointment> list = new ArrayList<>();

        String sql =
            "SELECT a.*, d.name AS doctor_name, p.name AS patient_name " +
            "FROM appointments a " +
            "JOIN doctors d ON a.doctor_id = d.id " +
            "JOIN patients p ON a.patient_id = p.id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Appointment a = new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("appointment_time"),
                        rs.getString("status")
                );

                a.setDoctorName(rs.getString("doctor_name"));
                a.setPatientName(rs.getString("patient_name"));

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
 }