package com.kultstyle.dao.interfaces;

import java.util.List;

import com.kultstyle.model.Wishlist;

public interface WishlistDAO {

    boolean addToWishlist(Wishlist wishlist);

    boolean removeFromWishlist(int wishlistId);

    boolean removeFromWishlistByUserAndProduct(int userId, int productId);

    boolean isProductInWishlist(int userId, int productId);

    List<Wishlist> getWishlistByUserId(int userId);
}