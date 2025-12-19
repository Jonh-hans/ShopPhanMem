package data.driver;

import java.sql.Connection;
import java.sql.DriverManager;
// QUAN TRỌNG: Phải import file Constants bạn vừa sửa
import data.utils.Constants; 

public class MySQLDriver {
    
    // Hàm này dùng để lấy kết nối
    public static Connection getConnection() {
        try {
            // 1. Nạp Driver (Bắt buộc với Tomcat cũ/NetBeans)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Kết nối bằng thông tin từ file Constants
            // Đừng viết cứng chuỗi "jdbc:..." vào đây nữa, hãy dùng biến
            return DriverManager.getConnection(Constants.DB_URL, Constants.USER, Constants.PASS);
            
        } catch (Exception e) {
            // In lỗi ra để biết nếu sai
            e.printStackTrace();
            return null;
        }
    }
}