<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Wishlist" %>
<%@ page import="com.kultstyle.model.Product" %>
<%@ page import="com.kultstyle.dao.interfaces.ProductDAO" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<section class="wishlist-section">
    <h1>My Wishlist</h1>

    <%
        List<Wishlist> wishlistItems = (List<Wishlist>) request.getAttribute("wishlistItems");
        ProductDAO productDAO = (ProductDAO) request.getAttribute("productDAO");

        if (wishlistItems != null && !wishlistItems.isEmpty()) {
    %>

    <div class="product-grid">
        <%
            for (Wishlist item : wishlistItems) {
                Product product = productDAO.getProductById(item.getProductId());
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

            <a href="${pageContext.request.contextPath}/remove-wishlist?wishlistId=<%= item.getWishlistId() %>"
               class="remove-btn">
                Remove
            </a>
        </div>

        <%
            }
        %>
    </div>

    <%
        } else {
    %>

    <div class="empty-cart">
        <h2>Your wishlist is empty</h2>
        <a href="${pageContext.request.contextPath}/products">Continue Shopping</a>
    </div>

    <%
        }
    %>
</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>