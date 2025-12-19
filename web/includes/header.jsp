<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<style>
    .navbar { background-color: #333; overflow: hidden; padding: 10px; }
    .navbar a { float: left; display: block; color: white; text-align: center; padding: 14px 16px; text-decoration: none; }
    .navbar a:hover { background-color: #ddd; color: black; }
    .navbar-right { float: right; }
</style>

<div class="navbar">
    <a href="home">🏠 Trang chủ</a>
    <a href="#">Phần mềm</a>
    
    <div class="navbar-right">
        <c:if test="${sessionScope.user == null}">
            <a href="login">Đăng nhập</a>
        </c:if>
        
        <c:if test="${sessionScope.user != null}">
            <a href="#">Xin chào, ${sessionScope.user.fullname}</a>
            
            <a href="logout" style="background: red;">Thoát</a>
        </c:if>
        
        <a href="cart.jsp">🛒 Giỏ hàng</a>
    </div>
</div>