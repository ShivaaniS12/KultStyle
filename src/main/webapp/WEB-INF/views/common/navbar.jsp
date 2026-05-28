<nav class="navbar">

    <div class="logo">
        <a href="${pageContext.request.contextPath}/home">
            KultStyle
        </a>
    </div>

    <ul class="nav-links">

        <li>
            <a href="${pageContext.request.contextPath}/home">Home</a>
        </li>

       

        <li>
            <a href="#" onclick="openAbout()">About</a>
        </li>

        <li>
            <a href="#" onclick="openContact()">Contact</a>
        </li>
        

        <%
            Object loggedUser = session.getAttribute("loggedUser");

            if (loggedUser == null) {
        %>

         
<li>
    <a href="${pageContext.request.contextPath}/login">Login</a>
</li>

<li>
    <a href="${pageContext.request.contextPath}/register">Register</a>
</li>

        <%
            } else {
        %>
             <li>
    <a href="${pageContext.request.contextPath}/products">
        Shop
    </a>
</li>

            <li>
                <a href="${pageContext.request.contextPath}/cart">Cart</a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/wishlist">Wishlist</a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/my-orders">My Orders</a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/profile">Profile</a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
            </li>

        <%
            }
        %>

    </ul>

</nav>

<%
    String uri = request.getRequestURI();

    if (session.getAttribute("userName") != null && uri.contains("/home")) {
%>

<div class="welcome-banner">
    Welcome, <%= session.getAttribute("userName") %>
</div>

<%
    }
%>


<!-- ABOUT POPUP -->
<div id="aboutPopup" class="popup-overlay">

    <div class="popup-box">

        <span class="close-btn" onclick="closeAbout()">
            &times;
        </span>

        <h2>About KultStyle</h2>

        <p>
            KultStyle is a modern fashion e-commerce web application
            developed using JSP, Servlets, JDBC and MySQL following
            MVC architecture.
        </p>

        <p>
            The platform allows users to browse fashion products,
            view product details, select sizes, add items to cart and wishlist,
            place orders and view order history.
        </p>

    </div>

</div>


<!-- CONTACT POPUP -->
<div id="contactPopup" class="popup-overlay">

    <div class="popup-box">

        <span class="close-btn" onclick="closeContact()">
            &times;
        </span>

        <h2>Contact Us</h2>

        <p><strong>Email:</strong> support@kultstyle.com</p>

        <p><strong>Phone:</strong> +91 9876543210</p>

        <p><strong>Location:</strong> Bengaluru, Karnataka, India</p>

    </div>

</div>
<%
    Object userForLoginPopup = session.getAttribute("loggedUser");

    if (userForLoginPopup == null) {
%>

<div id="loginScrollPopup" class="popup-overlay">

    <div class="popup-box">

        <span class="close-btn" onclick="closeLoginPopup()">
            &times;
        </span>

        <h2>Login Required</h2>

        <p>
            Please login to explore KultStyle products, add items to cart,
            wishlist and place orders.
        </p>

        <a href="${pageContext.request.contextPath}/login" class="popup-login-btn">
            Login Now
        </a>

    </div>

</div>

<%
    }
%>


<script>

    function openAbout() {
        document.getElementById("aboutPopup").style.display = "flex";
    }

    function closeAbout() {
        document.getElementById("aboutPopup").style.display = "none";
    }

    function openContact() {
        document.getElementById("contactPopup").style.display = "flex";
    }

    function closeContact() {
        document.getElementById("contactPopup").style.display = "none";
    }
    let loginPopupShown = false;

    window.addEventListener("scroll", function () {

        const loginPopup = document.getElementById("loginScrollPopup");

        if (loginPopup && !loginPopupShown && window.scrollY > 350) {
            loginPopup.style.display = "flex";
            loginPopupShown = true;
        }
    });

    function closeLoginPopup() {
        document.getElementById("loginScrollPopup").style.display = "none";
    }

</script>