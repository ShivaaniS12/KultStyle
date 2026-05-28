<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Product" %>
<%@ page import="com.kultstyle.model.ProductSize" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<%
    Product product = (Product) request.getAttribute("product");

    List<ProductSize> productSizes =
            (List<ProductSize>) request.getAttribute("productSizes");
%>

<section class="product-details-section">

    <%
        if (product != null) {
    %>

    <div class="product-details-image">
        <img src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>"
             alt="<%= product.getProductName() %>">
    </div>

    <div class="product-details-info">

        <p class="brand-name"><%= product.getBrand() %></p>

        <h1><%= product.getProductName() %></h1>

        <h2>₹<%= product.getPrice() %></h2>

        <p class="product-desc">
            <%= product.getDescription() %>
        </p>

        <div class="product-meta">

            <p><strong>Color:</strong> <%= product.getColor() %></p>

            <div class="size-box">

                <label><strong>Select Size:</strong></label>

                <select name="sizeId" id="sizeSelect">

                    <%
                        if (productSizes != null && !productSizes.isEmpty()) {

                            for (ProductSize ps : productSizes) {
                    %>

                                <option value="<%= ps.getSizeId() %>"
                                        data-stock="<%= ps.getStockQuantity() %>">

                                    <%= ps.getSize() %>

                                </option>

                    <%
                            }

                        } else {
                    %>

                            <option value="">Free Size</option>

                    <%
                        }
                    %>

                </select>

                <p id="stockText">
                    Available:
                    <%
                        if (productSizes != null && !productSizes.isEmpty()) {
                            out.print(productSizes.get(0).getStockQuantity());
                        } else {
                            out.print("Available");
                        }
                    %>
                </p>

            </div>

        </div>

        <div class="product-actions">

            <a href="${pageContext.request.contextPath}/add-to-cart?productId=<%= product.getProductId() %>"
               class="cart-btn">
                Add to Cart
            </a>

            <a href="${pageContext.request.contextPath}/add-to-wishlist?productId=<%= product.getProductId() %>"
               class="wishlist-btn">
                Add to Wishlist
            </a>

        </div>

    </div>

    <%
        } else {
    %>

        <h2>Product not found</h2>

    <%
        }
    %>

</section>

<script>
    const sizeSelect = document.getElementById("sizeSelect");
    const stockText = document.getElementById("stockText");

    if (sizeSelect) {
        sizeSelect.addEventListener("change", function () {
            const selectedOption = sizeSelect.options[sizeSelect.selectedIndex];
            const stock = selectedOption.getAttribute("data-stock");

            if (stock) {
                stockText.innerText = "Available: " + stock;
            }
        });
    }
</script>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>