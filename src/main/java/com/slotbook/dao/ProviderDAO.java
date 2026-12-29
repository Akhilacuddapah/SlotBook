
package com.slotbook.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.slotbook.model.Provider;
import com.slotbook.util.DBConnection;

public class ProviderDAO {

    // Get all providers
    public ArrayList<Provider> getAllProviders() {

        ArrayList<Provider> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM providers";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Provider p = new Provider();

                p.setProviderId(rs.getInt("provider_id"));
                p.setName(rs.getString("name"));
                p.setSpecialization(rs.getString("specialization"));
                p.setAvailableDays(rs.getString("available_days"));
                p.setAvailableTime(rs.getString("available_time"));

                list.add(p);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }


    // Doctor Login
    public Provider loginDoctor(String email, String password) {

        Provider provider = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM providers WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                provider = new Provider();

                provider.setProviderId(rs.getInt("provider_id"));
                provider.setName(rs.getString("name"));
                provider.setSpecialization(rs.getString("specialization"));
                provider.setAvailableDays(rs.getString("available_days"));
                provider.setAvailableTime(rs.getString("available_time"));
                provider.setEmail(rs.getString("email"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return provider;
    }
}
