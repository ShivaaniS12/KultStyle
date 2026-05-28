package com.kultstyle.test;

import java.util.List;

import com.kultstyle.dao.implementations.CategoryDAOImpl;
import com.kultstyle.dao.interfaces.CategoryDAO;
import com.kultstyle.model.Category;

public class CategoryDAOTest {

    public static void main(String[] args) {

        CategoryDAO categoryDAO = new CategoryDAOImpl();

        List<Category> categories = categoryDAO.getAllCategories();

        for (Category category : categories) {

            System.out.println("Category ID   : " + category.getCategoryId());
            System.out.println("Category Name : " + category.getCategoryName());
            System.out.println("---------------------------");
        }
    }
}