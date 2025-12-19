package controller;

import data.dao.Database;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.User;

// Servlet chỉ bắt các đường dẫn này, KHÔNG CÓ "/auth"
@WebServlet(name = "AuthServlet", urlPatterns = {"/login", "/register", "/logout"})
public class AuthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        
        if (path.equals("/logout")) {
            request.getSession().invalidate();
            response.sendRedirect("home");
        } else if (path.equals("/login")) {
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else if (path.equals("/register")) {
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        
        // --- XỬ LÝ ĐĂNG NHẬP VỚI DATABASE ---
        if (path.equals("/login")) {
            String user = request.getParameter("user");
            String pass = request.getParameter("pass");
            
            // Gọi Database để tìm user này
            User u = Database.getUserDao().findByUsername(user);
            
            // Logic kiểm tra:
            // 1. User phải tồn tại (u != null)
            // 2. Mật khẩu trong DB phải trùng với mật khẩu nhập (pass)
            if (u != null && u.getPassword().equals(pass)) {
                
                // Đăng nhập thành công -> Lưu vào Session
                request.getSession().setAttribute("user", u);
                
                // Nếu là admin thì vào trang admin, user thường thì về trang chủ
                if ("admin".equalsIgnoreCase(u.getRole())) {
                    response.sendRedirect("admin"); // (Mở cái này nếu đã làm trang admin)
                    response.sendRedirect("home"); 
                } else {
                    response.sendRedirect("home");
                }
                
            } else {
                // Đăng nhập thất bại
                request.setAttribute("error", "Sai tài khoản hoặc mật khẩu!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        }
        
       // ... Bên trong hàm doPost ...

if (path.equals("/register")) {
    String fullname = request.getParameter("fullname"); // Lấy họ tên
    String user = request.getParameter("user");
    String pass = request.getParameter("pass");
    String repass = request.getParameter("repass"); // Khớp với name bên JSP

    // 1. Kiểm tra mật khẩu nhập lại
    if (!pass.equals(repass)) {
        request.setAttribute("error", "Mật khẩu nhập lại không khớp!");
        request.getRequestDispatcher("register.jsp").forward(request, response);
    } else {
        // 2. Kiểm tra tài khoản đã tồn tại chưa
        if (Database.getUserDao().findByUsername(user) != null) {
             request.setAttribute("error", "Tên tài khoản '" + user + "' đã được sử dụng!");
             request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
            // 3. Tạo user mới (Role mặc định là 'user')
            // ID để 0 vì trong DB nó tự tăng (Auto Increment)
            User newUser = new User(0, user, pass, fullname, "user");
            
            // 4. Gọi hàm Insert
            Database.getUserDao().insert(newUser);
            
            // 5. Đăng ký xong chuyển về trang login
            response.sendRedirect("login");
        }
    }
}
    }
}