package com.kultstyle.controller;

import java.io.IOException;
import java.util.List;

import com.kultstyle.dao.implementations.ProductDAOImpl;
import com.kultstyle.dao.implementations.WishlistDAOImpl;
import com.kultstyle.dao.interfaces.ProductDAO;
import com.kultstyle.dao.interfaces.WishlistDAO;
import com.kultstyle.model.Wishlist;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/wishlist")
public class WishlistServlet extends HttpServlet {

    private WishlistDAO wishlistDAO;
    private ProductDAO productDAO;

    @Override
    public void init() throws ServletException {
        wishlistDAO = new WishlistDAOImpl();
        productDAO = new ProductDAOImpl();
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

        List<Wishlist> wishlistItems = wishlistDAO.getWishlistByUserId(userId);

        request.setAttribute("wishlistItems", wishlistItems);
        request.setAttribute("productDAO", productDAO);

        request.getRequestDispatcher("/WEB-INF/views/customer/wishlist.jsp")
               .forward(request, response);
    }
}