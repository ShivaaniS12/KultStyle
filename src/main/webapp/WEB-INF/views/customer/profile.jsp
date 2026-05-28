<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.kultstyle.model.User" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<%
    User user = (User) request.getAttribute("user");
%>

<section class="profile-section">

    <h1>My Profile</h1>

    <div class="profile-card">

        <div class="profile-header">
            <div class="profile-avatar">
                <%= user.getFullName().substring(0, 1).toUpperCase() %>
            </div>

            <div>
                <h2><%= user.getFullName() %></h2>
                <p><%= user.getEmail() %></p>
            </div>
        </div>

        <div class="profile-details">
            <div>
                <span>Full Name</span>
                <p><%= user.getFullName() %></p>
            </div>

            <div>
                <span>Email</span>
                <p><%= user.getEmail() %></p>
            </div>

            <div>
                <span>Phone</span>
                <p><%= user.getPhone() %></p>
            </div>

            <div>
                <span>Gender</span>
                <p><%= user.getGender() %></p>
            </div>

            <div class="full-row">
                <span>Address</span>
                <p><%= user.getAddress() %></p>
            </div>
        </div>

    </div>

</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>