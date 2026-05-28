package com.kultstyle.controller;

import java.io.IOException;
import java.util.List;

import com.kultstyle.dao.implementations.ProductDAOImpl;
import com.kultstyle.dao.implementations.ProductSizeDAOImpl;
import com.kultstyle.dao.interfaces.ProductDAO;
import com.kultstyle.dao.interfaces.ProductSizeDAO;
import com.kultstyle.model.Product;
import com.kultstyle.model.ProductSize;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product-details")
public class ProductDetailsServlet extends HttpServlet {

    private ProductDAO productDAO;
    private ProductSizeDAO productSizeDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAOImpl();
        productSizeDAO = new ProductSizeDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int productId = Integer.parseInt(request.getParameter("id"));

        Product product = productDAO.getProductById(productId);
        List<ProductSize> productSizes = productSizeDAO.getSizesByProductId(productId);

        request.setAttribute("product", product);
        request.setAttribute("productSizes", productSizes);

        request.getRequestDispatcher("/WEB-INF/views/customer/product-details.jsp")
               .forward(request, response);
    }
}