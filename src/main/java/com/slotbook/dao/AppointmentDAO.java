
package com.slotbook.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;

import com.slotbook.model.Appointment;
import com.slotbook.util.DBConnection;

public class AppointmentDAO {

    // Check whether a provider's slot is already booked
    public boolean isSlotBooked(int providerId, String date,String time) {

        boolean booked = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM appointments "
                       + "WHERE provider_id=? "
                       + "AND appointment_date=? "
                       + "AND appointment_time=? "
                       + "AND status IN ('PENDING','APPROVED')";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, providerId);
            ps.setDate(2, Date.valueOf(date));
            ps.setTime(3, Time.valueOf(time));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                booked = true;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return booked;
    }


    
    
    
    // Book an appointment
    public boolean bookAppointment(Appointment a) {

        boolean result = false;

        try {

            // First check whether the slot is available
            if (isSlotBooked(a.getProviderId(), a.getAppointmentDate(),a.getAppointmentTime())) {

                return false;
            }

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO appointments "
                       + "(user_id, provider_id, service_name, "
                       + "appointment_date, appointment_time, status) "
                       + "VALUES(?,?,?,?,?,'PENDING')";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getUserId());
            ps.setInt(2, a.getProviderId());
            ps.setString(3, a.getServiceName());
            ps.setDate(4, Date.valueOf(a.getAppointmentDate()));
            ps.setTime(5, Time.valueOf(a.getAppointmentTime()));

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return result;
    }

    
    
    
    

    // Get appointments of one customer
    public ArrayList<Appointment> getAppointmentsByUser(int userId) {

        ArrayList<Appointment> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT a.*, p.name AS provider_name "
                       + "FROM appointments a "
                       + "JOIN providers p "
                       + "ON a.provider_id = p.provider_id "
                       + "WHERE a.user_id=? "
                       + "ORDER BY a.appointment_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Appointment a = new Appointment();

                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setProviderId(rs.getInt("provider_id"));
                a.setProviderName(rs.getString("provider_name"));
                a.setServiceName(rs.getString("service_name"));
                a.setAppointmentDate(
                    rs.getDate("appointment_date").toString()
                );
                a.setAppointmentTime(
                    rs.getTime("appointment_time").toString()
                );
                a.setStatus(rs.getString("status"));

                list.add(a);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }


    // Cancel appointment
    public boolean cancelAppointment(int appointmentId, int userId) {

        boolean result = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE appointments "
                       + "SET status='CANCELLED' "
                       + "WHERE appointment_id=? "
                       + "AND user_id=? "
                       + "AND status='PENDING'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, appointmentId);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return result;
    }


    // Get all appointments (Admin)
    public ArrayList<Appointment> getAllAppointments() {

        ArrayList<Appointment> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT a.*, u.name AS customer_name, "
                       + "p.name AS provider_name "
                       + "FROM appointments a "
                       + "JOIN users u ON a.user_id=u.user_id "
                       + "JOIN providers p ON a.provider_id=p.provider_id "
                       + "ORDER BY a.appointment_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Appointment a = new Appointment();

                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setProviderId(rs.getInt("provider_id"));
                a.setProviderName(rs.getString("provider_name"));
                a.setCustomerName(rs.getString("customer_name"));
                a.setServiceName(rs.getString("service_name"));
                a.setAppointmentDate(
                    rs.getDate("appointment_date").toString()
                );
                a.setAppointmentTime(
                    rs.getTime("appointment_time").toString()
                );
                a.setStatus(rs.getString("status"));

                list.add(a);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }


    
    
    // Approve or reject appointment (Admin)
    public boolean updateAppointmentStatus(int appointmentId, String status) {

        boolean result = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE appointments "
                       + "SET status=? "
                       + "WHERE appointment_id=? "
                       + "AND status='PENDING'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, appointmentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return result;
    }

    // Get appointments belonging to one doctor
    public ArrayList<Appointment> getDoctorAppointments(int providerId) {

        ArrayList<Appointment> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT a.*, "
                       + "u.name AS customer_name, "
                       + "p.name AS provider_name "
                       + "FROM appointments a "
                       + "JOIN users u ON a.user_id = u.user_id "
                       + "JOIN providers p ON a.provider_id = p.provider_id "
                       + "WHERE a.provider_id = ? "
                       + "ORDER BY a.appointment_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, providerId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Appointment a = new Appointment();

                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setProviderId(rs.getInt("provider_id"));
                a.setCustomerName(rs.getString("customer_name"));
                a.setProviderName(rs.getString("provider_name"));
                a.setServiceName(rs.getString("service_name"));

                a.setAppointmentDate(
                    rs.getDate("appointment_date").toString()
                );

                a.setAppointmentTime(
                    rs.getTime("appointment_time").toString()
                );

                a.setStatus(rs.getString("status"));

                list.add(a);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }

}
