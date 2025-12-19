package model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public void add(CartItem item) {
        // Kiểm tra xem món này đã có trong giỏ chưa
        for (CartItem i : items) {
            if (i.getProduct().getId() == item.getProduct().getId()) {
                // Nếu có rồi thì cộng thêm số lượng
                i.setQuantity(i.getQuantity() + item.getQuantity());
                return;
            }
        }
        // Nếu chưa có thì thêm mới
        items.add(item);
    }

    public void remove(int id) {
        for (CartItem i : items) {
            if (i.getProduct().getId() == id) {
                items.remove(i);
                return;
            }
        }
    }

    public double getTotal() {
        double total = 0;
        for (CartItem i : items) {
            total += i.getProduct().getPrice() * i.getQuantity();
        }
        return total;
    }

    public List<CartItem> getItems() {
        return items;
    }
}
