package controller;

import data.dao.Database;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.Cart;
import model.User;

@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null) {
            request.setAttribute("error", "Vui lòng đăng nhập!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        if (cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect("cart");
            return;
        }

        // --- DEBUG KIỂM TRA DỮ LIỆU ---
        System.out.println("=== CHECKOUT DEBUG ===");
        System.out.println("User: " + user.getUsername());
        System.out.println("User ID: " + user.getId()); // Nếu cái này = 0 là lỗi do UserImpl
        System.out.println("Tổng tiền: " + cart.getTotal());
        // ------------------------------

        try {
            // Gọi hàm lưu
            Database.getOrderDao().insertOrder(user, cart);
            
            // Xóa giỏ hàng và báo thành công
            session.removeAttribute("cart");
            response.sendRedirect("success.jsp");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("cart");
        }
    }
}