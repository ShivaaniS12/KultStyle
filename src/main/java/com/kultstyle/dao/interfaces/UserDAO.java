package com.kultstyle.dao.interfaces;

import java.util.List;
import com.kultstyle.model.User;

public interface UserDAO {

    boolean registerUser(User user);

    User loginUser(String email, String password);

    User getUserById(int userId);

    User getUserByEmail(String email);

    boolean updateUser(User user);

    boolean updatePassword(int userId, String newPassword);

    boolean deleteUser(int userId);

    List<User> getAllUsers();

    boolean isEmailExists(String email);

    boolean isPhoneExists(String phone);
}