package com.kultstyle.dao.interfaces;

import java.util.List;

import com.kultstyle.model.Payment;

public interface PaymentDAO {

    boolean addPayment(Payment payment);

    Payment getPaymentByOrderId(int orderId);

    boolean updatePaymentStatus(int orderId, String status);

    List<Payment> getAllPayments();
}