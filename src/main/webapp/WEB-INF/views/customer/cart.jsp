<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Cart" %>
<%@ page import="com.kultstyle.model.Product" %>
<%@ page import="com.kultstyle.dao.interfaces.ProductDAO" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<section class="cart-section">
    <h1>My Cart</h1>

    <%
        List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
        ProductDAO productDAO = (ProductDAO) request.getAttribute("productDAO");
        Double cartTotal = (Double) request.getAttribute("cartTotal");

        if (cartItems != null && !cartItems.isEmpty()) {
    %>

    <div class="cart-container">

        <div class="cart-items">

            <%
                for (Cart item : cartItems) {
                    Product product = productDAO.getProductById(item.getProductId());
            %>

            <div class="cart-card">
                <img src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>"
                     alt="<%= product.getProductName() %>">

                <div class="cart-info">
                    <h3><%= product.getProductName() %></h3>
                    <p><%= product.getBrand() %></p>
                    <p>Size: <%= product.getSize() %></p>
                    <p>Color: <%= product.getColor() %></p>
                    <h4>₹<%= product.getPrice() %></h4>
                    <form action="${pageContext.request.contextPath}/update-cart" method="post" class="quantity-form">
    <input type="hidden" name="cartId" value="<%= item.getCartId() %>">

    <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1">

    <button type="submit">Update</button>
</form>

<a href="${pageContext.request.contextPath}/remove-cart?cartId=<%= item.getCartId() %>" 
   class="remove-btn">
   Remove
</a>
                </div>
            </div>

            <%
                }
            %>

        </div>

        <div class="cart-summary">
            <h2>Order Summary</h2>
            <p>Total Amount</p>
            <h3>₹<%= cartTotal %></h3>

           <a href="${pageContext.request.contextPath}/checkout" class="checkout-btn">
    Proceed to Checkout
</a>
        </div>

    </div>

    <%
        } else {
    %>

    <div class="empty-cart">
        <h2>Your cart is empty</h2>
        <a href="${pageContext.request.contextPath}/products">Continue Shopping</a>
    </div>

    <%
        }
    %>
</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>