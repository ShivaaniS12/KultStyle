package com.kultstyle.dao.interfaces;

import java.util.List;
import com.kultstyle.model.Admin;

public interface AdminDAO {

    Admin loginAdmin(String email, String password);

    Admin getAdminById(int adminId);

    boolean addAdmin(Admin admin);

    boolean updateAdmin(Admin admin);

    boolean deleteAdmin(int adminId);

    List<Admin> getAllAdmins();
}