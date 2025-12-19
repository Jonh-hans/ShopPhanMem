<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đăng ký tài khoản</title>
        <style>
            body { font-family: Arial, sans-serif; background-color: #f4f4f4; }
            .login-container { 
                width: 350px; 
                margin: 50px auto; 
                padding: 30px; 
                background: white; 
                border-radius: 8px; 
                box-shadow: 0 0 10px rgba(0,0,0,0.1); 
            }
            input { 
                width: 100%; 
                padding: 12px; 
                margin: 10px 0; 
                box-sizing: border-box; 
                border: 1px solid #ccc;
                border-radius: 4px;
            }
            button { 
                width: 100%; 
                padding: 12px; 
                background: #28a745; /* Màu xanh lá cho nút đăng ký */
                color: white; 
                border: none; 
                cursor: pointer; 
                font-weight: bold;
                border-radius: 4px;
            }
            button:hover { background: #218838; }
            .error { color: red; text-align: center; margin-bottom: 10px; }
        </style>
    </head>
    <body>
        <jsp:include page="includes/header.jsp"></jsp:include>
        
        <div class="login-container">
            <h2 style="text-align: center">Đăng Ký Tài Khoản</h2>
            
            <h4 class="error">${error}</h4>
            
            <form action="register" method="post">
                <input type="text" name="fullname" placeholder="Họ và tên đầy đủ" required>
                
                <input type="text" name="user" placeholder="Tên đăng nhập" required>
                
                <input type="password" name="pass" placeholder="Mật khẩu" required>
                
                <input type="password" name="repass" placeholder="Nhập lại mật khẩu" required>
                
                <button type="submit">ĐĂNG KÝ NGAY</button>
            </form>
            
            <p style="text-align: center; margin-top: 15px;">
                <a href="login.jsp" style="text-decoration: none; color: blue;">Đã có tài khoản? Đăng nhập</a>
            </p>
        </div>
    </body>
</html>