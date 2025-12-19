package data.dao;
import model.User;

public interface UserDao {
    User findByUsername(String username);
    void insert(User user); // Dùng cho đăng ký
    User login(String username, String password);
}