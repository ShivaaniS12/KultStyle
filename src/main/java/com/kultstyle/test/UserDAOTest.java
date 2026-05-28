package com.kultstyle.test;

import java.util.List;

import com.kultstyle.dao.implementations.UserDAOImpl;
import com.kultstyle.dao.interfaces.UserDAO;
import com.kultstyle.model.User;

public class UserDAOTest {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAOImpl();

        List<User> users = userDAO.getAllUsers();

        for (User user : users) {

            System.out.println("User ID : " + user.getUserId());
            System.out.println("Name    : " + user.getFullName());
            System.out.println("Email   : " + user.getEmail());
            System.out.println("Phone   : " + user.getPhone());
            System.out.println("Gender  : " + user.getGender());
            System.out.println("Address : " + user.getAddress());

            System.out.println("---------------------------");
        }
    }
}