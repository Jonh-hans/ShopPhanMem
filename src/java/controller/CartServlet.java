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
import model.CartItem;
import model.Product;

@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");
        String pidRaw = request.getParameter("pid"); // Lấy ID dạng chuỗi để kiểm tra

        // --- IN RA MÀN HÌNH OUTPUT ĐỂ BẮT LỖI ---
        System.out.println("--- DEBUG CART ---");
        System.out.println("Action: " + action);
        System.out.println("Product ID nhận được: " + pidRaw);
        // ----------------------------------------

        try {
            if ("add".equals(action)) {
                if (pidRaw == null || pidRaw.isEmpty()) {
                    System.out.println("LỖI: ID sản phẩm bị rỗng! Kiểm tra lại detail.jsp");
                } else {
                    int id = Integer.parseInt(pidRaw);
                    Product p = Database.getProductDao().findById(id);
                    if (p != null) {
                        CartItem item = new CartItem(p, 1);
                        cart.add(item);
                        System.out.println("-> Đã thêm thành công: " + p.getName());
                    } else {
                        System.out.println("-> LỖI: Không tìm thấy sản phẩm trong Database!");
                    }
                }
            }
            
            if ("delete".equals(action)) {
                int id = Integer.parseInt(pidRaw);
                cart.remove(id);
            }
        } catch (Exception e) {
            System.out.println("LỖI CartServlet: " + e.toString());
            e.printStackTrace();
        }

        response.sendRedirect("cart");
    }
}