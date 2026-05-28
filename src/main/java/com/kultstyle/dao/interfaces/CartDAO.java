package com.kultstyle.dao.interfaces;

import java.util.List;

import com.kultstyle.model.Cart;

public interface CartDAO {

    boolean addToCart(Cart cart);

    boolean updateCartQuantity(int cartId, int quantity);

    boolean removeFromCart(int cartId);

    boolean clearCartByUserId(int userId);

    Cart getCartItem(int userId, int productId);

    List<Cart> getCartByUserId(int userId);

    double getCartTotal(int userId);
}