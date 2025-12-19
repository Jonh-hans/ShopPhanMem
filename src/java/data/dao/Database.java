package data.dao;

import data.impl.CategoryImpl;
import data.impl.ProductImpl;
import data.impl.UserImpl;
import data.impl.OrderImpl; // <--- Nhớ import cái này

public class Database {
    public static CategoryDao getCategoryDao() {
        return new CategoryImpl();
    }
    
    public static ProductDao getProductDao() {
        return new ProductImpl();
    }
    
    public static UserDao getUserDao() {
        return new UserImpl();
    }
    
    // --- THÊM HÀM NÀY ---
    public static OrderDao getOrderDao() {
        return new OrderImpl();
    }
}