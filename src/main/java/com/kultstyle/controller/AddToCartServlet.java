package com.kultstyle.controller;

import java.io.IOException;

import com.kultstyle.dao.implementations.CartDAOImpl;
import com.kultstyle.dao.interfaces.CartDAO;
import com.kultstyle.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add-to-cart")
public class AddToCartServlet extends HttpServlet {

    private CartDAO cartDAO;

    @Override
    public void init() throws ServletException {
        cartDAO = new CartDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        int productId = Integer.parseInt(request.getParameter("productId"));

        Cart existingCartItem = cartDAO.getCartItem(userId, productId);

        if (existingCartItem != null) {
            int newQuantity = existingCartItem.getQuantity() + 1;
            cartDAO.updateCartQuantity(existingCartItem.getCartId(), newQuantity);
        } else {
            Cart cart = new Cart();
            cart.setUserId(userId);
            cart.setProductId(productId);
            cart.setQuantity(1);

            cartDAO.addToCart(cart);
        }

        response.sendRedirect(request.getContextPath() + "/cart");
    }
}