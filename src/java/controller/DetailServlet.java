package controller;

import data.dao.Database;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Product;

@WebServlet(name = "DetailServlet", urlPatterns = {"/detail"})
public class DetailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Lấy id từ URL (ví dụ: detail?pid=1)
            int id = Integer.parseInt(request.getParameter("pid"));
            Product p = Database.getProductDao().findById(id);
            
            // --- QUAN TRỌNG: PHẢI ĐẶT TÊN LÀ "detail" CHO KHỚP VỚI JSP ---
            request.setAttribute("detail", p); 
            // -------------------------------------------------------------
            
            request.getRequestDispatcher("detail.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }
}