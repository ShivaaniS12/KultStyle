package com.kultstyle.controller;

import java.io.IOException;

import com.kultstyle.dao.implementations.CartDAOImpl;
import com.kultstyle.dao.interfaces.CartDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/remove-cart")
public class RemoveCartServlet extends HttpServlet {

    private CartDAO cartDAO;

    @Override
    public void init() throws ServletException {
        cartDAO = new CartDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int cartId = Integer.parseInt(request.getParameter("cartId"));

        cartDAO.removeFromCart(cartId);

        response.sendRedirect(request.getContextPath() + "/cart");
    }
}