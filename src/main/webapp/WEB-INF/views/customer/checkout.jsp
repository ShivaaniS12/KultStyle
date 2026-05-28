<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Cart" %>
<%@ page import="com.kultstyle.model.Product" %>
<%@ page import="com.kultstyle.model.User" %>
<%@ page import="com.kultstyle.dao.interfaces.ProductDAO" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<%
    User user = (User) session.getAttribute("loggedUser");
    List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
    ProductDAO productDAO = (ProductDAO) request.getAttribute("productDAO");
    Double cartTotal = (Double) request.getAttribute("cartTotal");
%>

<section class="checkout-section">

    <h1>Checkout</h1>

    <div class="checkout-container">

        <div class="checkout-left">

            <div class="checkout-box">
                <h2>Delivery Details</h2>

                <p><strong>Name:</strong> <%= user.getFullName() %></p>
                <p><strong>Phone:</strong> <%= user.getPhone() %></p>
                <p><strong>Email:</strong> <%= user.getEmail() %></p>
                <p><strong>Address:</strong> <%= user.getAddress() %></p>
            </div>

            <div class="checkout-box">
                <h2>Payment Method</h2>

                <form action="${pageContext.request.contextPath}/place-order" method="post">

                    <label class="payment-option">
                        <input type="radio" name="paymentMethod" value="COD" checked>
                        Cash on Delivery
                    </label>

                    <label class="payment-option">
                        <input type="radio" name="paymentMethod" value="UPI">
                        UPI
                    </label>

                    <label class="payment-option">
                        <input type="radio" name="paymentMethod" value="Card">
                        Debit / Credit Card
                    </label>

                    <button type="submit" class="place-order-btn">
                        Place Order
                    </button>
                </form>
            </div>

        </div>

        <div class="checkout-right">
            <div class="checkout-box">
                <h2>Order Summary</h2>

                <%
                    if (cartItems != null) {
                        for (Cart item : cartItems) {
                            Product product = productDAO.getProductById(item.getProductId());
                %>

                <div class="summary-item">
                    <div>
                        <h4><%= product.getProductName() %></h4>
                        <p>Qty: <%= item.getQuantity() %></p>
                    </div>

                    <p>₹<%= product.getPrice() * item.getQuantity() %></p>
                </div>

                <%
                        }
                    }
                %>

                <hr>

                <div class="summary-total">
                    <h3>Total</h3>
                    <h3>₹<%= cartTotal %></h3>
                </div>
            </div>
        </div>

    </div>

</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>r̥