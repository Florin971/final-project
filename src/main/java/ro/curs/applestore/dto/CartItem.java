package ro.curs.applestore.dto;

import java.math.BigDecimal;

public class CartItem {
    private final Long productId;
    private final String name;
    private final String imageUrl;
    private final BigDecimal unitPrice;
    private int quantity;

    public CartItem(Long productId, String name, String imageUrl, BigDecimal unitPrice, int quantity) {
        this.productId = productId;
        this.name = name;
        this.imageUrl = imageUrl;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }
    public BigDecimal getLineTotal(){
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public Long getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
