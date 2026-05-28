package com.kultstyle.controller;

import java.io.IOException;

import com.kultstyle.dao.implementations.WishlistDAOImpl;
import com.kultstyle.dao.interfaces.WishlistDAO;
import com.kultstyle.model.Wishlist;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add-to-wishlist")
public class AddToWishlistServlet extends HttpServlet {

    private WishlistDAO wishlistDAO;

    @Override
    public void init() throws ServletException {
        wishlistDAO = new WishlistDAOImpl();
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

        boolean exists = wishlistDAO.isProductInWishlist(userId, productId);

        if (!exists) {
            Wishlist wishlist = new Wishlist();
            wishlist.setUserId(userId);
            wishlist.setProductId(productId);

            wishlistDAO.addToWishlist(wishlist);
        }

        response.sendRedirect(request.getContextPath() + "/wishlist");
    }
}