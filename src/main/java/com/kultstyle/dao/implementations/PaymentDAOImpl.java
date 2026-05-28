package com.kultstyle.dao.implementations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.kultstyle.dao.interfaces.PaymentDAO;
import com.kultstyle.model.Payment;
import com.kultstyle.util.DBConnection;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public boolean addPayment(Payment payment) {
        boolean status = false;

        String query = "INSERT INTO payments(order_id, payment_method, payment_status) VALUES (?, ?, ?)";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, payment.getOrderId());
            ps.setString(2, payment.getPaymentMethod());
            ps.setString(3, payment.getPaymentStatus());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public Payment getPaymentByOrderId(int orderId) {
        Payment payment = null;

        String query = "SELECT * FROM payments WHERE order_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                payment = extractPayment(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return payment;
    }

    @Override
    public boolean updatePaymentStatus(int orderId, String status) {
        boolean result = false;

        String query = "UPDATE payments SET payment_status=? WHERE order_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, orderId);

            result = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();

        String query = "SELECT * FROM payments ORDER BY payment_date DESC";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                payments.add(extractPayment(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return payments;
    }

    private Payment extractPayment(ResultSet rs) throws Exception {

        Payment payment = new Payment();

        payment.setPaymentId(rs.getInt("payment_id"));
        payment.setOrderId(rs.getInt("order_id"));
        payment.setPaymentMethod(rs.getString("payment_method"));
        payment.setPaymentStatus(rs.getString("payment_status"));
        payment.setPaymentDate(rs.getString("payment_date"));

        return payment;
    }
}