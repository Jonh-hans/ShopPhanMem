package data.impl;

import data.dao.OrderDao;
import data.driver.MySQLDriver;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import model.Cart;
import model.CartItem;
import model.User;

public class OrderImpl implements OrderDao {

    @Override
    public void insertOrder(User u, Cart c) {
        Connection conn = null;
        try {
            conn = MySQLDriver.getConnection();
            
            // --- DEBUG: In ra để kiểm tra xem code có chạy vào đây không ---
            System.out.println("Bắt đầu lưu đơn hàng cho User ID: " + u.getId());
            
            // 1. INSERT VÀO BẢNG ORDERS (Dùng cột 'created_at')
            String sqlOrder = "INSERT INTO orders(user_id, total_money, created_at) VALUES(?, ?, NOW())";
            PreparedStatement st = conn.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS);
            st.setInt(1, u.getId());
            st.setDouble(2, c.getTotal());
            
            int rows = st.executeUpdate(); // Chạy lệnh insert
            if (rows == 0) {
                System.out.println("LỖI: Không insert được vào bảng orders");
                return;
            }

            // 2. LẤY ID ĐƠN HÀNG VỪA TẠO
            ResultSet rs = st.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) {
                orderId = rs.getInt(1);
            }
            System.out.println("Đã tạo đơn hàng mới với ID: " + orderId);

            // 3. INSERT VÀO BẢNG ORDER_DETAILS (Dùng cột 'num')
            String sqlDetail = "INSERT INTO order_details(order_id, product_id, price, num) VALUES(?, ?, ?, ?)";
            PreparedStatement stDetail = conn.prepareStatement(sqlDetail);
            
            for (CartItem item : c.getItems()) {
                stDetail.setInt(1, orderId);
                stDetail.setInt(2, item.getProduct().getId());
                stDetail.setDouble(3, item.getProduct().getPrice());
                stDetail.setInt(4, item.getQuantity()); // Java là quantity -> DB là num
                
                stDetail.executeUpdate();
            }
            
            conn.close();
            System.out.println("Lưu Database THÀNH CÔNG HOÀN TOÀN!");
            
        } catch (Exception e) {
            // NẾU CÓ LỖI, NÓ SẼ HIỆN Ở ĐÂY
            System.out.println("!!! LỖI NGHIÊM TRỌNG TRONG ORDER IMPL !!!");
            e.printStackTrace(); // In chi tiết lỗi ra cửa sổ Output
        }
    }
}