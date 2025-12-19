package data.impl;

import data.dao.ProductDao;
import data.driver.MySQLDriver;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Product;

public class ProductImpl implements ProductDao {

    @Override
    public List<Product> findAll() {
        return search("", 0);
    }

    @Override
    public Product findById(int id) {
        // (Giữ nguyên logic cũ, chỉ tập trung debug hàm search trước)
        try {
            Connection con = MySQLDriver.getConnection();
            String sql = "SELECT * FROM products WHERE id = ?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return new Product(
                    rs.getInt("id"), rs.getInt("id_category"), rs.getString("name"),
                    rs.getDouble("price"), rs.getInt("quantity"), rs.getString("image"),
                    rs.getString("description"), rs.getBoolean("status")
                );
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Product> search(String keyword, int categoryId) {
        List<Product> list = new ArrayList<>();
        
        System.out.println("--- BẮT ĐẦU TÌM KIẾM ---");
        System.out.println("Từ khóa: " + keyword);
        System.out.println("Danh mục ID: " + categoryId);

        try {
            // 1. Kiểm tra kết nối
            Connection con = MySQLDriver.getConnection();
            if (con == null) {
                System.out.println("LỖI: Không thể kết nối đến Database (con == null)");
                return list; 
            }
            System.out.println("Kết nối Database thành công!");

            // 2. Chuẩn bị SQL
            String sql = "SELECT * FROM products WHERE 1=1";
            
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql += " AND LOWER(name) LIKE LOWER(?)";
            }
            if (categoryId > 0) {
                sql += " AND id_category = ?";
            }
            
            System.out.println("SQL: " + sql);

            PreparedStatement st = con.prepareStatement(sql);
            int index = 1;
            if (keyword != null && !keyword.trim().isEmpty()) {
                st.setString(index++, "%" + keyword.trim() + "%");
            }
            if (categoryId > 0) {
                st.setInt(index++, categoryId);
            }
            
            // 3. Chạy lệnh và lấy dữ liệu
            ResultSet rs = st.executeQuery();
            int count = 0;
            while (rs.next()) {
                count++;
                String name = rs.getString("name");
                System.out.println("Tìm thấy SP số " + count + ": " + name); // In tên sản phẩm ra xem
                
                list.add(new Product(
                    rs.getInt("id"),
                    rs.getInt("id_category"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"),
                    rs.getString("image"),
                    rs.getString("description"),
                    rs.getBoolean("status")
                ));
            }
            
            if (count == 0) {
                System.out.println("CẢNH BÁO: SQL chạy thành công nhưng KHÔNG CÓ DÒNG DỮ LIỆU NÀO (0 results).");
                System.out.println("-> Hãy kiểm tra lại bảng 'products' trong Database xem có dữ liệu không?");
            }

            con.close();
        } catch (Exception e) { 
            System.out.println("!!! CÓ LỖI XẢY RA TRONG QUÁ TRÌNH LẤY DỮ LIỆU !!!");
            e.printStackTrace(); // In chi tiết lỗi ra màn hình Output
        }
        
        System.out.println("--- KẾT THÚC TÌM KIẾM (Số lượng: " + list.size() + ") ---");
        return list;
    }
}