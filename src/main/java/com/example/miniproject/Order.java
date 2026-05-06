package com.example.miniproject;

public class Order {

    private final String orderId;
    private final String customerName;
    private final String orderDate;
    private final String category;
    private final String deliveryType;
    private final String totalAmount;
    private final String status;

    public Order(String orderId, String customerName, String orderDate,
                 String category, String deliveryType, String totalAmount, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.category = category;
        this.deliveryType = deliveryType;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getOrderDate() { return orderDate; }
    public String getCategory() { return category; }
    public String getDeliveryType() { return deliveryType; }
    public String getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
}