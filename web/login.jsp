<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đăng nhập</title>
        <style>
            body { font-family: sans-serif; background-color: #f4f4f4; }
            .login-box { 
                width: 350px; 
                margin: 100px auto; 
                padding: 30px; 
                background: white; 
                border-radius: 8px; 
                box-shadow: 0 0 10px rgba(0,0,0,0.1); 
                text-align: center; 
            }
            h2 { color: #333; }
            input { 
                width: 90%; 
                padding: 12px; 
                margin: 10px 0; 
                border: 1px solid #ddd; 
                border-radius: 4px; 
            }
            button { 
                width: 96%; 
                padding: 12px; 
                background: #007bff; 
                color: white; 
                border: none; 
                cursor: pointer; 
                font-size: 16px; 
                border-radius: 4px; 
                font-weight: bold;
            }
            button:hover { background: #0056b3; }
            .error { color: red; font-size: 14px; margin-bottom: 10px; }
            a { text-decoration: none; color: #007bff; }
        </style>
    </head>
    <body>
        <div class="login-box">
            <h2>Đăng Nhập</h2>
            
            <h4 class="error">${error}</h4>
            
            <form action="login" method="post">
                
                <input type="text" name="user" placeholder="Tên đăng nhập" required>
                <input type="password" name="pass" placeholder="Mật khẩu" required>
                
                <button type="submit">ĐĂNG NHẬP</button>
            </form>
            
            <br>
            <p>Chưa có tài khoản? <a href="register.jsp">Đăng ký ngay</a></p>
            <a href="home">Quay về trang chủ</a>
        </div>
    </body>
</html>