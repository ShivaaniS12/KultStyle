package com.kultstyle.controller;

import java.io.IOException;
import java.util.List;

import com.kultstyle.dao.implementations.CategoryDAOImpl;
import com.kultstyle.dao.implementations.ProductDAOImpl;
import com.kultstyle.dao.interfaces.CategoryDAO;
import com.kultstyle.dao.interfaces.ProductDAO;
import com.kultstyle.model.Category;
import com.kultstyle.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductDAO productDAO;
    private CategoryDAO categoryDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAOImpl();
        categoryDAO = new CategoryDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String categoryId = request.getParameter("categoryId");

        List<Product> products;

        if (categoryId != null && !categoryId.isEmpty()) {
            products = productDAO.getProductsByCategory(Integer.parseInt(categoryId));
        } else {
            products = productDAO.getAllProducts();
        }

        List<Category> categories = categoryDAO.getAllCategories();

        request.setAttribute("products", products);
        request.setAttribute("categories", categories);

        request.getRequestDispatcher("/WEB-INF/views/customer/products.jsp")
               .forward(request, response);
    }
}