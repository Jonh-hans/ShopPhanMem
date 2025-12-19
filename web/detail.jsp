<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>${detail.name} - Chi tiết</title>
        <style>
            body { font-family: sans-serif; background-color: #f4f4f4; }
            .main-content { display: flex; width: 70%; margin: 50px auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
            .left { width: 40%; text-align: center; }
            .left img { max-width: 100%; height: auto; }
            .right { width: 60%; padding-left: 30px; }
            .price { color: red; font-size: 24px; font-weight: bold; }
            .btn-buy { background: red; color: white; padding: 10px 20px; text-decoration: none; border: none; cursor: pointer; font-size: 16px; border-radius: 5px; }
        </style>
    </head>
    <body>
        <jsp:include page="includes/header.jsp"></jsp:include>

        <div class="main-content">
            <div class="left">
                <img src="images/${detail.image}" alt="${detail.name}">
            </div>
            <div class="right">
                <h1>${detail.name}</h1>
                <p class="price">${String.format("%,.0f", detail.price)} đ</p>
                <p><strong>Mô tả sản phẩm:</strong></p>
                <p>${detail.description}</p>
                
                <br>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="pid" value="${detail.id}">
                    <button type="submit" class="btn-buy">Thêm vào giỏ hàng</button>
                </form>
            </div>
        </div>
    </body>
</html>