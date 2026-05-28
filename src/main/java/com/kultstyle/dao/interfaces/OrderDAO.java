package com.kultstyle.dao.interfaces;

import java.util.List;

import com.kultstyle.model.Order;

public interface OrderDAO {

    int placeOrder(Order order);

    boolean updateOrderStatus(int orderId, String status);

    boolean cancelOrder(int orderId);

    Order getOrderById(int orderId);

    List<Order> getOrdersByUserId(int userId);

    List<Order> getAllOrders();
}