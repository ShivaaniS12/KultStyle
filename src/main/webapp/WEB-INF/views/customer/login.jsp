<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<section class="auth-section">

    <div class="shine-card">

        <div class="auth-box login-shine-box">

            <h2>Login</h2>

            <p>Welcome back to KultStyle.</p>

            <%
                String errorMessage =
                (String) request.getAttribute("errorMessage");

                if (errorMessage != null) {
            %>

                <p class="error-message">
                    <%= errorMessage %>
                </p>

            <%
                }
            %>

            <form action="${pageContext.request.contextPath}/login" method="post">

                <input type="email"
                       name="email"
                       placeholder="Email Address"
                       required>

                <input type="password"
                       name="password"
                       placeholder="Password"
                       required>

                <button type="submit">
                    Login
                </button>

            </form>

            <p class="auth-link">
                New to KultStyle?
                <a href="${pageContext.request.contextPath}/register">
                    Create Account
                </a>
            </p>

        </div>

    </div>

</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>