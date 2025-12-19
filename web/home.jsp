<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cửa hàng phần mềm</title>
        <style>
            body { font-family: sans-serif; margin: 0; background-color: #f4f4f4; }
            .container { width: 80%; margin: 20px auto; display: flex; flex-wrap: wrap; gap: 20px; }
            .card { background: white; width: 23%; padding: 15px; box-shadow: 0 0 10px rgba(0,0,0,0.1); text-align: center; border-radius: 8px; box-sizing: border-box; }
            .card img { max-width: 100%; height: 150px; object-fit: contain; }
            .price { color: red; font-weight: bold; font-size: 18px; }
            .btn { display: inline-block; padding: 8px 15px; background: blue; color: white; text-decoration: none; border-radius: 5px; margin-top: 10px; }
            
            /* CSS THANH TÌM KIẾM */
            .search-box { 
                text-align: center; 
                margin: 20px auto; 
                padding: 20px; 
                background: white; 
                width: 80%;
                border-radius: 8px;
                box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            }
            .search-box select, .search-box input { 
                padding: 10px; 
                margin: 5px; 
                border-radius: 5px; 
                border: 1px solid #ccc;
                width: 200px;
            }
            .search-box button { 
                padding: 10px 20px;
                background: #28a745; 
                color: white; 
                cursor: pointer; 
                border: none; 
                font-weight: bold;
                border-radius: 5px;
            }
            .search-box button:hover { background: #218838; }
        </style>
    </head>
    <body>
        <jsp:include page="includes/header.jsp"></jsp:include>
        
        <div class="search-box">
            <form action="home" method="get">
                <select name="cid">
                    <option value="0">-- Tất cả danh mục --</option>
                    <c:forEach items="${categories}" var="c">
                        <option value="${c.id}" ${c.id == cid ? 'selected' : ''}>${c.name}</option>
                    </c:forEach>
                </select>
                
                <input type="text" name="key" placeholder="Nhập tên phần mềm..." value="${key}">
                
                <button type="submit">🔍 Tìm kiếm</button>
            </form>
        </div>
        
        <h1 style="text-align: center;">Danh sách phần mềm</h1>
        
        <div class="container">
            <c:if test="${empty products}">
                <div style="width: 100%; text-align: center; color: red;">
                    <h3>Không tìm thấy sản phẩm nào!</h3>
                    <p>Hãy thử tìm từ khóa khác hoặc chọn "Tất cả danh mục"</p>
                </div>
            </c:if>

            <c:forEach items="${products}" var="p">
                <div class="card">
                    <img src="images/${p.image}" onerror="this.src='https://via.placeholder.com/150'">
                    <h3>${p.name}</h3>
                    <p class="price">${String.format("%,.0f", p.price)} đ</p>
                    <a href="detail?pid=${p.id}" class="btn">Xem chi tiết</a>
                </div>
            </c:forEach>
        </div>
    </body>
</html>