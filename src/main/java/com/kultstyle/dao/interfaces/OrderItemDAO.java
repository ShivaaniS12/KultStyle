package com.kultstyle.dao.interfaces;

import java.util.List;

import com.kultstyle.model.OrderItem;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem orderItem);

    List<OrderItem> getOrderItemsByOrderId(int orderId);

    boolean deleteOrderItemsByOrderId(int orderId);
}