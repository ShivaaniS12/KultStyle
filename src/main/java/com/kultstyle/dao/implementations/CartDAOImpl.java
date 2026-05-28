package com.kultstyle.dao.implementations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.kultstyle.dao.interfaces.CartDAO;
import com.kultstyle.model.Cart;
import com.kultstyle.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    @Override
    public boolean addToCart(Cart cart) {
        boolean status = false;

        String query = "INSERT INTO cart(user_id, product_id, quantity) VALUES (?, ?, ?)";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, cart.getUserId());
            ps.setInt(2, cart.getProductId());
            ps.setInt(3, cart.getQuantity());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean updateCartQuantity(int cartId, int quantity) {
        boolean status = false;

        String query = "UPDATE cart SET quantity=? WHERE cart_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean removeFromCart(int cartId) {
        boolean status = false;

        String query = "DELETE FROM cart WHERE cart_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, cartId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean clearCartByUserId(int userId) {
        boolean status = false;

        String query = "DELETE FROM cart WHERE user_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public Cart getCartItem(int userId, int productId) {
        Cart cart = null;

        String query = "SELECT * FROM cart WHERE user_id=? AND product_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                cart = extractCart(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cart;
    }

    @Override
    public List<Cart> getCartByUserId(int userId) {
        List<Cart> cartList = new ArrayList<>();

        String query = "SELECT * FROM cart WHERE user_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                cartList.add(extractCart(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cartList;
    }

    @Override
    public double getCartTotal(int userId) {
        double total = 0;

        String query = "SELECT SUM(c.quantity * p.price) AS total "
                     + "FROM cart c "
                     + "JOIN products p ON c.product_id = p.product_id "
                     + "WHERE c.user_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    private Cart extractCart(ResultSet rs) throws Exception {

        Cart cart = new Cart();

        cart.setCartId(rs.getInt("cart_id"));
        cart.setUserId(rs.getInt("user_id"));
        cart.setProductId(rs.getInt("product_id"));
        cart.setQuantity(rs.getInt("quantity"));
        cart.setAddedAt(rs.getString("added_at"));

        return cart;
    }
}