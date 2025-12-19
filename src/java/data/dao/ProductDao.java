package data.dao;
import java.util.List;
import model.Product;

public interface ProductDao {
    List<Product> findAll();
    Product findById(int id);
    
    // THÊM DÒNG NÀY: Hàm tìm kiếm đa năng
    List<Product> search(String keyword, int categoryId);
}