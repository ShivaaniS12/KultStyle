<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Order" %>
<%@ page import="com.kultstyle.model.OrderItem" %>
<%@ page import="com.kultstyle.model.Payment" %>
<%@ page import="com.kultstyle.model.Product" %>
<%@ page import="com.kultstyle.dao.interfaces.ProductDAO" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<%
    Order order = (Order) request.getAttribute("order");
    List<OrderItem> orderItems = (List<OrderItem>) request.getAttribute("orderItems");
    Payment payment = (Payment) request.getAttribute("payment");
    ProductDAO productDAO = (ProductDAO) request.getAttribute("productDAO");
%>

<section class="order-details-section">

    <%
        if (order != null) {
    %>

    <h1>Order Details</h1>

    <div class="order-info-box">
        <p><strong>Order ID:</strong> #<%= order.getOrderId() %></p>
        <p><strong>Order Date:</strong> <%= order.getOrderDate() %></p>
        <p><strong>Order Status:</strong> <%= order.getOrderStatus() %></p>
        <p><strong>Total Amount:</strong> ₹<%= order.getTotalAmount() %></p>

        <%
            if (payment != null) {
        %>
            <p><strong>Payment Method:</strong> <%= payment.getPaymentMethod() %></p>
            <p><strong>Payment Status:</strong> <%= payment.getPaymentStatus() %></p>
        <%
            }
        %>
    </div>

    <h2>Products</h2>

    <div class="order-items-list">

        <%
            if (orderItems != null) {
                for (OrderItem item : orderItems) {
                    Product product = productDAO.getProductById(item.getProductId());
        %>

        <div class="order-item-card">
            <img src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>"
                 alt="<%= product.getProductName() %>">

            <div>
                <h3><%= product.getProductName() %></h3>
                <p><%= product.getBrand() %></p>
                <p>Quantity: <%= item.getQuantity() %></p>
                <p>Price: ₹<%= item.getPrice() %></p>
                <p>Subtotal: ₹<%= item.getPrice() * item.getQuantity() %></p>
            </div>
        </div>

        <%
                }
            }
        %>

    </div>

    <a href="${pageContext.request.contextPath}/my-orders" class="back-btn">
        Back to My Orders
    </a>

    <%
        } else {
    %>

    <div class="empty-cart">
        <h2>Order not found</h2>
        <a href="${pageContext.request.contextPath}/my-orders">Back to My Orders</a>
    </div>

    <%
        }
    %>

</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>