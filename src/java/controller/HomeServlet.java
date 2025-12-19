package controller;

import data.dao.Database;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Product;
import model.Category;

@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy tham số tìm kiếm từ URL
        String key = request.getParameter("key");
        String cidRaw = request.getParameter("cid");
        int cid = 0;
        
        try {
            if (cidRaw != null) cid = Integer.parseInt(cidRaw);
        } catch (Exception e) { cid = 0; }
        
        if (key == null) key = "";

        // 2. Gọi Database lấy danh sách sản phẩm và danh mục
        List<Product> listProduct = Database.getProductDao().search(key, cid);
        List<Category> listCategory = Database.getCategoryDao().findAll(); 
        
        // 3. Gửi dữ liệu sang trang JSP
        request.setAttribute("products", listProduct);
        request.setAttribute("categories", listCategory);
        
        // Gửi lại từ khóa để giữ trên thanh tìm kiếm
        request.setAttribute("key", key); 
        request.setAttribute("cid", cid);

        // 4. Chuyển hướng về trang hiển thị
        request.getRequestDispatcher("home.jsp").forward(request, response);
    }
}