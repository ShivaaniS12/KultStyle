package com.kultstyle.dao.interfaces;

import java.util.List;

import com.kultstyle.model.ProductSize;

public interface ProductSizeDAO {

    List<ProductSize> getSizesByProductId(int productId);

    ProductSize getProductSizeById(int sizeId);

    boolean updateSizeStock(int sizeId, int stockQuantity);
}