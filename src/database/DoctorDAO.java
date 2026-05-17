package database;

import model.Doctor;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

	    public static void addDoctor(Doctor doctor) {
	        String sql = "INSERT INTO doctors(name, specialization, schedule, user_id) VALUES(?,?,?,?)";

	        try (
	                Connection conn = DBConnection.getConnection();
	                PreparedStatement ps = conn.prepareStatement(sql)
	        ) {
	            ps.setString(1, doctor.getName());
	            ps.setString(2, doctor.getSpecialization());
	            ps.setString(3, doctor.getSchedule());
	            ps.setInt(4, doctor.getUserId());

	            ps.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

    public static List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement("SELECT * FROM doctors");
                ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
            	list.add(new Doctor(
            	        rs.getInt("id"),
            	        rs.getString("name"),
            	        rs.getString("specialization"),
            	        rs.getString("schedule"),
            	        rs.getInt("user_id")
            	));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public static Doctor findByUserId(int userId) {
        String sql = "SELECT * FROM doctors WHERE user_id=?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getString("schedule"),
            	        rs.getInt("user_id")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}