package com.kultstyle.dao.implementations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.kultstyle.dao.interfaces.CategoryDAO;
import com.kultstyle.model.Category;
import com.kultstyle.util.DBConnection;

public class CategoryDAOImpl implements CategoryDAO {

    @Override
    public boolean addCategory(Category category) {
        boolean status = false;

        String query = "INSERT INTO categories(category_name) VALUES (?)";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, category.getCategoryName());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean updateCategory(Category category) {
        boolean status = false;

        String query = "UPDATE categories SET category_name=? WHERE category_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, category.getCategoryName());
            ps.setInt(2, category.getCategoryId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean deleteCategory(int categoryId) {
        boolean status = false;

        String query = "DELETE FROM categories WHERE category_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, categoryId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public Category getCategoryById(int categoryId) {
        Category category = null;

        String query = "SELECT * FROM categories WHERE category_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, categoryId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                category = extractCategory(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return category;
    }

    @Override
    public Category getCategoryByName(String categoryName) {
        Category category = null;

        String query = "SELECT * FROM categories WHERE category_name=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, categoryName);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                category = extractCategory(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return category;
    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();

        String query = "SELECT * FROM categories";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                categories.add(extractCategory(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return categories;
    }

    private Category extractCategory(ResultSet rs) throws Exception {

        Category category = new Category();

        category.setCategoryId(rs.getInt("category_id"));
        category.setCategoryName(rs.getString("category_name"));
        category.setCreatedAt(rs.getString("created_at"));

        return category;
    }
}