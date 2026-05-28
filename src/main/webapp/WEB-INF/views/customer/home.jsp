<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Product" %>
<%@ page import="com.kultstyle.model.Category" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<section class="hero">
    <div class="hero-content">
        <h1>New In Style</h1>
        <p>Discover modern fashion collections made for everyday confidence.</p>
        <a href="${pageContext.request.contextPath}/products" class="hero-btn">Shop Now</a>
    </div>
</section>

<section class="section">
    <h2>Shop By Category</h2>

    <div class="category-grid">
        <%
            List<Category> categories = (List<Category>) request.getAttribute("categories");

            if (categories != null) {
                for (Category category : categories) {
        %>
                   <a href="${pageContext.request.contextPath}/products?categoryId=<%= category.getCategoryId() %>" 
   class="category-card">
    <h3><%= category.getCategoryName() %></h3>
</a>
        <%
                }
            }
        %>
    </div>
</section>

<section class="section">
    <h2>Latest Products</h2>

    <div class="product-grid">
        <%
            List<Product> latestProducts = (List<Product>) request.getAttribute("latestProducts");

            if (latestProducts != null) {
                for (Product product : latestProducts) {
        %>
                    <div class="product-card">
                        <img src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>" alt="<%= product.getProductName() %>">

                        <h3><%= product.getProductName() %></h3>
                        <p><%= product.getBrand() %></p>
                        <h4>₹<%= product.getPrice() %></h4>

                        <a href="${pageContext.request.contextPath}/product-details?id=<%= product.getProductId() %>" class="view-btn">
                            View Details
                        </a>
                    </div>
        <%
                }
            }
        %>
    </div>
</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>