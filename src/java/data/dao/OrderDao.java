package data.dao;
import model.Cart;
import model.User;

public interface OrderDao {
    void insertOrder(User u, Cart c);
}
