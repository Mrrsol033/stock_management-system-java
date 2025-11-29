package edu.istad.program.stock.model;

import java.math.BigDecimal;

public class SaleRecord {
    private String id;
    private Product product;
    private int quantity;
    private BigDecimal total;
    private String soldBy;

    public SaleRecord(String id, Product product, int quantity, String soldBy) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.soldBy = soldBy;
        // calculate total automatically
        this.total = product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getSoldBy() {
        return soldBy;
    }

    public void setSoldBy(String soldBy) {
        this.soldBy = soldBy;
    }
}
