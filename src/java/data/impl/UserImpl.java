package data.impl;

import data.dao.UserDao;
import data.driver.MySQLDriver;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.User;

public class UserImpl implements UserDao {

    // --- 1. HÀM LOGIN (QUAN TRỌNG NHẤT - Đang thiếu) ---
    @Override
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try {
            Connection con = MySQLDriver.getConnection();
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, username);
            st.setString(2, password);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("fullname"),
                    rs.getString("role") // Lấy role (admin/user) từ database
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // --- 2. HÀM TÌM KIẾM THEO USERNAME (Dùng để check trùng khi đăng ký) ---
    @Override
    public User findByUsername(String username) {
        try {
            Connection con = MySQLDriver.getConnection();
            String sql = "SELECT * FROM users WHERE username = ?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, username);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id"), 
                    rs.getString("username"), 
                    rs.getString("password"), 
                    rs.getString("fullname"), 
                    rs.getString("role")
                );
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    // --- 3. HÀM ĐĂNG KÝ (Thêm người dùng mới) ---
    @Override
    public void insert(User user) {
        try {
            Connection con = MySQLDriver.getConnection();
            // Mặc định khi đăng ký mới thì role là 'user'
            String sql = "INSERT INTO users(username, password, fullname, role) VALUES(?,?,?,?)";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, user.getUsername());
            st.setString(2, user.getPassword());
            st.setString(3, user.getFullname());
            st.setString(4, "user"); 
            st.executeUpdate();
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}