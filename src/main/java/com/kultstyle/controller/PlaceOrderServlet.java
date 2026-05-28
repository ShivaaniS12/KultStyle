package com.kultstyle.controller;

import java.io.IOException;
import java.util.List;

import com.kultstyle.dao.implementations.CartDAOImpl;
import com.kultstyle.dao.implementations.OrderDAOImpl;
import com.kultstyle.dao.implementations.OrderItemDAOImpl;
import com.kultstyle.dao.implementations.PaymentDAOImpl;
import com.kultstyle.dao.implementations.ProductDAOImpl;
import com.kultstyle.dao.interfaces.CartDAO;
import com.kultstyle.dao.interfaces.OrderDAO;
import com.kultstyle.dao.interfaces.OrderItemDAO;
import com.kultstyle.dao.interfaces.PaymentDAO;
import com.kultstyle.dao.interfaces.ProductDAO;
import com.kultstyle.model.Cart;
import com.kultstyle.model.Order;
import com.kultstyle.model.OrderItem;
import com.kultstyle.model.Payment;
import com.kultstyle.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/place-order")
public class PlaceOrderServlet extends HttpServlet {

    private CartDAO cartDAO;
    private ProductDAO productDAO;
    private OrderDAO orderDAO;
    private OrderItemDAO orderItemDAO;
    private PaymentDAO paymentDAO;

    @Override
    public void init() throws ServletException {
        cartDAO = new CartDAOImpl();
        productDAO = new ProductDAOImpl();
        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();
        paymentDAO = new PaymentDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        String paymentMethod = request.getParameter("paymentMethod");

        List<Cart> cartItems = cartDAO.getCartByUserId(userId);
        double cartTotal = cartDAO.getCartTotal(userId);

        if (cartItems == null || cartItems.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(cartTotal);
        order.setOrderStatus("Placed");

        int orderId = orderDAO.placeOrder(order);

        if (orderId > 0) {

            for (Cart cartItem : cartItems) {

                Product product = productDAO.getProductById(cartItem.getProductId());

                OrderItem orderItem = new OrderItem();
                orderItem.setOrderId(orderId);
                orderItem.setProductId(product.getProductId());
                orderItem.setQuantity(cartItem.getQuantity());
                orderItem.setPrice(product.getPrice());

                orderItemDAO.addOrderItem(orderItem);

                int updatedStock = product.getStockQuantity() - cartItem.getQuantity();
                productDAO.updateStock(product.getProductId(), updatedStock);
            }

            Payment payment = new Payment();
            payment.setOrderId(orderId);
            payment.setPaymentMethod(paymentMethod);

            if ("COD".equals(paymentMethod)) {
                payment.setPaymentStatus("Pending");
            } else {
                payment.setPaymentStatus("Paid");
            }

            paymentDAO.addPayment(payment);

            cartDAO.clearCartByUserId(userId);

            response.sendRedirect(request.getContextPath() + "/order-success?orderId=" + orderId);

        } else {
            response.sendRedirect(request.getContextPath() + "/checkout");
        }
    }
}