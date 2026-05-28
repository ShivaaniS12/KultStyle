package com.kultstyle.controller;

import java.io.IOException;
import java.util.List;

import com.kultstyle.dao.implementations.OrderDAOImpl;
import com.kultstyle.dao.implementations.OrderItemDAOImpl;
import com.kultstyle.dao.implementations.PaymentDAOImpl;
import com.kultstyle.dao.implementations.ProductDAOImpl;
import com.kultstyle.dao.interfaces.OrderDAO;
import com.kultstyle.dao.interfaces.OrderItemDAO;
import com.kultstyle.dao.interfaces.PaymentDAO;
import com.kultstyle.dao.interfaces.ProductDAO;
import com.kultstyle.model.Order;
import com.kultstyle.model.OrderItem;
import com.kultstyle.model.Payment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/order-details")
public class OrderDetailsServlet extends HttpServlet {

    private OrderDAO orderDAO;
    private OrderItemDAO orderItemDAO;
    private ProductDAO productDAO;
    private PaymentDAO paymentDAO;

    @Override
    public void init() throws ServletException {
        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();
        productDAO = new ProductDAOImpl();
        paymentDAO = new PaymentDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int orderId = Integer.parseInt(request.getParameter("orderId"));

        Order order = orderDAO.getOrderById(orderId);
        List<OrderItem> orderItems = orderItemDAO.getOrderItemsByOrderId(orderId);
        Payment payment = paymentDAO.getPaymentByOrderId(orderId);

        request.setAttribute("order", order);
        request.setAttribute("orderItems", orderItems);
        request.setAttribute("payment", payment);
        request.setAttribute("productDAO", productDAO);

        request.getRequestDispatcher("/WEB-INF/views/customer/order-details.jsp")
               .forward(request, response);
    }
}