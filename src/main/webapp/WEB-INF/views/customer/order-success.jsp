<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.kultstyle.model.Order" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<%
    Order order = (Order) request.getAttribute("order");
%>

<section class="success-section">
    <div class="success-box">
        <h1>Order Placed Successfully!</h1>

        <%
            if (order != null) {
        %>

        <p>Thank you for shopping with KultStyle.</p>
        <h3>Order ID: #<%= order.getOrderId() %></h3>
        <h3>Total Amount: ₹<%= order.getTotalAmount() %></h3>
        <h3>Status: <%= order.getOrderStatus() %></h3>

        <a href="${pageContext.request.contextPath}/my-orders" class="success-btn">
            View My Orders
        </a>

        <a href="${pageContext.request.contextPath}/products" class="success-btn secondary">
            Continue Shopping
        </a>

        <%
            }
        %>
    </div>
</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>