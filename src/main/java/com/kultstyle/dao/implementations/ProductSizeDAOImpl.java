package com.kultstyle.dao.implementations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.kultstyle.dao.interfaces.ProductSizeDAO;
import com.kultstyle.model.ProductSize;
import com.kultstyle.util.DBConnection;

public class ProductSizeDAOImpl implements ProductSizeDAO {

    private static final String GET_SIZES_BY_PRODUCT_ID =
            "SELECT * FROM product_sizes WHERE product_id = ?";

    private static final String GET_PRODUCT_SIZE_BY_ID =
            "SELECT * FROM product_sizes WHERE size_id = ?";

    private static final String UPDATE_SIZE_STOCK =
            "UPDATE product_sizes SET stock_quantity = ? WHERE size_id = ?";

    @Override
    public List<ProductSize> getSizesByProductId(int productId) {

        List<ProductSize> sizes = new ArrayList<>();

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(GET_SIZES_BY_PRODUCT_ID);

            preparedStatement.setInt(1, productId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                ProductSize productSize = new ProductSize();

                productSize.setSizeId(resultSet.getInt("size_id"));
                productSize.setProductId(resultSet.getInt("product_id"));
                productSize.setSize(resultSet.getString("size"));
                productSize.setStockQuantity(resultSet.getInt("stock_quantity"));

                sizes.add(productSize);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return sizes;
    }

    @Override
    public ProductSize getProductSizeById(int sizeId) {

        ProductSize productSize = null;

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(GET_PRODUCT_SIZE_BY_ID);

            preparedStatement.setInt(1, sizeId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                productSize = new ProductSize();

                productSize.setSizeId(resultSet.getInt("size_id"));
                productSize.setProductId(resultSet.getInt("product_id"));
                productSize.setSize(resultSet.getString("size"));
                productSize.setStockQuantity(resultSet.getInt("stock_quantity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productSize;
    }

    @Override
    public boolean updateSizeStock(int sizeId, int stockQuantity) {

        boolean status = false;

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(UPDATE_SIZE_STOCK);

            preparedStatement.setInt(1, stockQuantity);
            preparedStatement.setInt(2, sizeId);

            int rowsAffected = preparedStatement.executeUpdate();

            status = rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}