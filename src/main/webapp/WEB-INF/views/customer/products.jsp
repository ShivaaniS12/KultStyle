<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Product" %>
<%@ page import="com.kultstyle.model.Category" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<section class="shop-banner">

    <div class="shop-banner-overlay">

        <h1>KultStyle Collection</h1>

        <p>
            Explore fashion essentials curated for every style.
        </p>

    </div>

</section>
<section class="shop-section">

    <aside class="shop-sidebar">
        <h3>Categories</h3>

        <a href="${pageContext.request.contextPath}/products">All Products</a>

        <%
            List<Category> categories = (List<Category>) request.getAttribute("categories");

            if (categories != null) {
                for (Category category : categories) {
        %>
                    <a href="${pageContext.request.contextPath}/products?categoryId=<%= category.getCategoryId() %>">
                        <%= category.getCategoryName() %>
                    </a>
        <%
                }
            }
        %>
    </aside>

    <div class="shop-content">
        <div class="shop-topbar">
            <h2>Products</h2>
        </div>

        <div class="product-grid">
            <%
                List<Product> products = (List<Product>) request.getAttribute("products");

                if (products != null && !products.isEmpty()) {
                    for (Product product : products) {
            %>
                        <div class="product-card">
                            <img src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>" 
                                 alt="<%= product.getProductName() %>">

                            <h3><%= product.getProductName() %></h3>
                            <p><%= product.getBrand() %></p>
                            <h4>₹<%= product.getPrice() %></h4>

                            <a href="${pageContext.request.contextPath}/product-details?id=<%= product.getProductId() %>" 
                               class="view-btn">
                                View Details
                            </a>
                        </div>
            <%
                    }
                } else {
            %>
                    <p>No products found.</p>
            <%
                }
            %>
        </div>
    </div>

</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>