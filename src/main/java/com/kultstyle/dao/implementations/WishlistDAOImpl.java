package com.kultstyle.dao.implementations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.kultstyle.dao.interfaces.WishlistDAO;
import com.kultstyle.model.Wishlist;
import com.kultstyle.util.DBConnection;

public class WishlistDAOImpl implements WishlistDAO {

    @Override
    public boolean addToWishlist(Wishlist wishlist) {
        boolean status = false;

        String query = "INSERT INTO wishlist(user_id, product_id) VALUES (?, ?)";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, wishlist.getUserId());
            ps.setInt(2, wishlist.getProductId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean removeFromWishlist(int wishlistId) {
        boolean status = false;

        String query = "DELETE FROM wishlist WHERE wishlist_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, wishlistId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean removeFromWishlistByUserAndProduct(int userId, int productId) {
        boolean status = false;

        String query = "DELETE FROM wishlist WHERE user_id=? AND product_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean isProductInWishlist(int userId, int productId) {
        boolean exists = false;

        String query = "SELECT wishlist_id FROM wishlist WHERE user_id=? AND product_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            ResultSet rs = ps.executeQuery();

            exists = rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }

    @Override
    public List<Wishlist> getWishlistByUserId(int userId) {
        List<Wishlist> wishlistItems = new ArrayList<>();

        String query = "SELECT * FROM wishlist WHERE user_id=?";

        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                wishlistItems.add(extractWishlist(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return wishlistItems;
    }

    private Wishlist extractWishlist(ResultSet rs) throws Exception {

        Wishlist wishlist = new Wishlist();

        wishlist.setWishlistId(rs.getInt("wishlist_id"));
        wishlist.setUserId(rs.getInt("user_id"));
        wishlist.setProductId(rs.getInt("product_id"));
        wishlist.setAddedAt(rs.getString("added_at"));

        return wishlist;
    }
}