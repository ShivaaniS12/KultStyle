<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<section class="auth-section">
    <div class="auth-box">
        <h2>Create Account</h2>
        <p>Join KultStyle and start shopping your favourite fashion.</p>

        <form action="${pageContext.request.contextPath}/register" method="post">

            <input type="text" name="fullName" placeholder="Full Name" required>

            <input type="email" name="email" placeholder="Email Address" required>

            <input type="text" name="phone" placeholder="Phone Number" required>

            <input type="password" name="password" placeholder="Password" required>

            <select name="gender" required>
                <option value="">Select Gender</option>
                <option value="Female">Female</option>
                <option value="Male">Male</option>
                <option value="Other">Other</option>
            </select>

            <textarea name="address" placeholder="Address" required></textarea>

            <button type="submit">Register</button>
        </form>

        <p class="auth-link">
            Already have an account?
            <a href="${pageContext.request.contextPath}/login">Login</a>
        </p>
    </div>
</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>