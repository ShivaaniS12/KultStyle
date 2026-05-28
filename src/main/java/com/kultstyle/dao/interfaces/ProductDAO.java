package com.kultstyle.dao.interfaces;

import java.util.List;

import com.kultstyle.model.Product;

public interface ProductDAO {

    boolean addProduct(Product product);

    boolean updateProduct(Product product);

    boolean deleteProduct(int productId);

    Product getProductById(int productId);

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(int categoryId);

    List<Product> searchProducts(String keyword);

    List<Product> getLatestProducts();

    boolean updateStock(int productId, int quantity);
}