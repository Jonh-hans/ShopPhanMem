package data.impl;

import data.dao.CategoryDao;
import data.driver.MySQLDriver;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Category;

public class CategoryImpl implements CategoryDao {
    @Override
    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        try {
            Connection con = MySQLDriver.getConnection();
            String sql = "SELECT * FROM categories";
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}