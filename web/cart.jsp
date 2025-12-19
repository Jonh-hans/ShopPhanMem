<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Giỏ hàng của bạn</title>
        <style>
            table { width: 80%; margin: 20px auto; border-collapse: collapse; }
            th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
            th { background-color: #f2f2f2; }
            .total { text-align: right; font-weight: bold; font-size: 20px; margin-right: 10%; }
        </style>
    </head>
    <body>
        <jsp:include page="includes/header.jsp"></jsp:include>
        
        <h2 style="text-align: center">Giỏ Hàng</h2>
        
        <table>
            <tr>
                <th>Sản phẩm</th>
                <th>Giá</th>
                <th>Số lượng</th>
                <th>Thành tiền</th>
            </tr>
            <c:forEach items="${sessionScope.cart.items}" var="i">
                <tr>
                    <td>${i.product.name}</td>
                    <td>${String.format("%,.0f", i.product.price)}</td>
                    <td>${i.quantity}</td>
                    <td>${String.format("%,.0f", i.product.price * i.quantity)}</td>
                </tr>
            </c:forEach>
        </table>
        
        <p class="total">Tổng cộng: ${String.format("%,.0f", sessionScope.cart.total)} đ</p>
        
        <div style="text-align: center">
            <a href="home" style="padding: 10px 20px; background: gray; color: white; text-decoration: none;">Tiếp tục mua</a>
            <a href="checkout" style="padding: 10px 20px; background: red; color: white; text-decoration: none;">Thanh toán</a>
        </div>
    </body>
</html>
