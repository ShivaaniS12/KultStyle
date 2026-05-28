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

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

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

        List<Product> latestProducts = productDAO.getLatestProducts();
        List<Category> categories = categoryDAO.getAllCategories();

        request.setAttribute("latestProducts", latestProducts);
        request.setAttribute("categories", categories);

        request.getRequestDispatcher("/WEB-INF/views/customer/home.jsp")
               .forward(request, response);
    }
}