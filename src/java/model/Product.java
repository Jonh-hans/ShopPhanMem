package model;

public class Product {
    private int id;
    private int id_category;
    private String name;
    private double price;
    private int quantity;
    private String image;
    private String description;
    private boolean status;

    // --- QUAN TRỌNG: BỔ SUNG HÀM NÀY ĐỂ HẾT LỖI ---
    public Product() {
    }
    // ----------------------------------------------

    // Constructor đầy đủ của bạn (Giữ nguyên)
    public Product(int id, int id_category, String name, double price, int quantity, String image, String description, boolean status) {
        this.id = id;
        this.id_category = id_category;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.image = image;
        this.description = description;
        this.status = status;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getId_category() { return id_category; }
    public void setId_category(int id_category) { this.id_category = id_category; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}