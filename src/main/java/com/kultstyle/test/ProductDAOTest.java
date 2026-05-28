package com.kultstyle.test;

import java.util.List;

import com.kultstyle.dao.implementations.ProductDAOImpl;
import com.kultstyle.dao.interfaces.ProductDAO;
import com.kultstyle.model.Product;

public class ProductDAOTest {

    public static void main(String[] args) {

        ProductDAO productDAO = new ProductDAOImpl();

        List<Product> products = productDAO.getAllProducts();

        for (Product product : products) {

            System.out.println("Product ID    : " + product.getProductId());
            System.out.println("Product Name  : " + product.getProductName());
            System.out.println("Brand         : " + product.getBrand());
            System.out.println("Price         : " + product.getPrice());
            System.out.println("Stock         : " + product.getStockQuantity());
            System.out.println("Color         : " + product.getColor());
            System.out.println("Category ID   : " + product.getCategoryId());

            System.out.println("-----------------------------------");
        }
    }
}