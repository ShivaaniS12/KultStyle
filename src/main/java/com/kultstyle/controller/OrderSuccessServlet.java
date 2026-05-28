package com.kultstyle.controller;

import java.io.IOException;

import com.kultstyle.dao.implementations.OrderDAOImpl;
import com.kultstyle.dao.interfaces.OrderDAO;
import com.kultstyle.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/order-success")
public class OrderSuccessServlet extends HttpServlet {

    private OrderDAO orderDAO;

    @Override
    public void init() throws ServletException {
        orderDAO = new OrderDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(request.getParameter("orderId"));

        Order order = orderDAO.getOrderById(orderId);

        request.setAttribute("order", order);

        request.getRequestDispatcher("/WEB-INF/views/customer/order-success.jsp")
               .forward(request, response);
    }
}