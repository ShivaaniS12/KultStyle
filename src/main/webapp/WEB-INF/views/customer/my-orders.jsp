<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.kultstyle.model.Order" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<section class="orders-section">
    <h1>My Orders</h1>

    <%
        List<Order> orders = (List<Order>) request.getAttribute("orders");

        if (orders != null && !orders.isEmpty()) {
    %>

    <div class="orders-table">
        <table>
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Total Amount</th>
                    <th>Status</th>
                    <th>Order Date</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>
                <%
                    for (Order order : orders) {
                %>

                <tr>
                    <td>#<%= order.getOrderId() %></td>
                    <td>₹<%= order.getTotalAmount() %></td>
                    <td><%= order.getOrderStatus() %></td>
                    <td><%= order.getOrderDate() %></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/order-details?orderId=<%= order.getOrderId() %>"
                           class="table-btn">
                            View Details
                        </a>
                    </td>
                </tr>

                <%
                    }
                %>
            </tbody>
        </table>
    </div>

    <%
        } else {
    %>

    <div class="empty-cart">
        <h2>No orders found</h2>
        <a href="${pageContext.request.contextPath}/products">Start Shopping</a>
    </div>

    <%
        }
    %>
</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>