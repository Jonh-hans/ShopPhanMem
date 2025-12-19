package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.User;

@WebServlet(name = "AdminServlet", urlPatterns = {"/admin"})
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        // Lấy user từ session (Lưu ý: AuthServlet bạn lưu tên là "user")
        User user = (User) session.getAttribute("user");
        
        // KIỂM TRA BẢO MẬT:
        // 1. Chưa đăng nhập (user == null)
        // 2. Hoặc role không phải "admin"
        if (user == null || !"admin".equalsIgnoreCase(user.getRole())) {
            // Đuổi về trang chủ
            response.sendRedirect("home"); 
            return;
        }

        // Nếu đúng là Admin -> Cho vào trang quản trị
        request.getRequestDispatcher("admin.jsp").forward(request, response);
    }
}