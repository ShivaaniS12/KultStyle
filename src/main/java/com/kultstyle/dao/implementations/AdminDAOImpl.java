package com.kultstyle.dao.implementations;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.kultstyle.dao.interfaces.AdminDAO;
import com.kultstyle.model.Admin;
import com.kultstyle.util.DBConnection;

public class AdminDAOImpl implements AdminDAO {

    @Override
    public Admin loginAdmin(String email, String password) {
        Admin admin = null;

        String query = "SELECT * FROM admin WHERE email=? AND password=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                admin = extractAdmin(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return admin;
    }

    @Override
    public Admin getAdminById(int adminId) {
        Admin admin = null;

        String query = "SELECT * FROM admin WHERE admin_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, adminId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                admin = extractAdmin(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return admin;
    }

    @Override
    public boolean addAdmin(Admin admin) {
        boolean status = false;

        String query = "INSERT INTO admin(full_name, email, password) VALUES (?, ?, ?)";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, admin.getFullName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean updateAdmin(Admin admin) {
        boolean status = false;

        String query = "UPDATE admin SET full_name=?, email=?, password=? WHERE admin_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, admin.getFullName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());
            ps.setInt(4, admin.getAdminId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean deleteAdmin(int adminId) {
        boolean status = false;

        String query = "DELETE FROM admin WHERE admin_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, adminId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<Admin> getAllAdmins() {
        List<Admin> admins = new ArrayList<>();

        String query = "SELECT * FROM admin";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                admins.add(extractAdmin(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return admins;
    }

    private Admin extractAdmin(ResultSet rs) throws Exception {

        Admin admin = new Admin();

        admin.setAdminId(rs.getInt("admin_id"));
        admin.setFullName(rs.getString("full_name"));
        admin.setEmail(rs.getString("email"));
        admin.setPassword(rs.getString("password"));
        admin.setCreatedAt(rs.getString("created_at"));

        return admin;
    }
}