package com.kultstyle.controller;

import java.io.IOException;

import com.kultstyle.dao.implementations.WishlistDAOImpl;
import com.kultstyle.dao.interfaces.WishlistDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/remove-wishlist")
public class RemoveWishlistServlet extends HttpServlet {

    private WishlistDAO wishlistDAO;

    @Override
    public void init() throws ServletException {
        wishlistDAO = new WishlistDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int wishlistId = Integer.parseInt(request.getParameter("wishlistId"));

        wishlistDAO.removeFromWishlist(wishlistId);

        response.sendRedirect(request.getContextPath() + "/wishlist");
    }
}