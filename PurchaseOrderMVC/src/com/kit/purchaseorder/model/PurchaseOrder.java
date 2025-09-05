package com.kit.purchaseorder.model;

import java.sql.Date;

public class PurchaseOrder {
    private int id;
    private String customerName;
    private Date orderDate;

    public PurchaseOrder() {
        // Default constructor
    }

    public PurchaseOrder(String customerName, Date orderDate) {
        this.customerName = customerName;
        this.orderDate = orderDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }
}
