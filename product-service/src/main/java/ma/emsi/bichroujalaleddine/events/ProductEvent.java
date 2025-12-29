package ma.emsi.bichroujalaleddine.events;

public class ProductEvent {
    private Long userId;
    private String productName;
    private double price;
    public ProductEvent() {}
    public ProductEvent(Long userId, String productName, double
            price) {
        this.userId = userId;
        this.productName = productName;
        this.price = price;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}

