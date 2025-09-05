package com.kit.purchaseorder.controller;
import java.sql.Date;
import com.kit.purchaseorder.model.*;
import com.kit.purchaseorder.model.dao.OrderDAO;
import java.util.*;
public class OrderController {
    OrderDAO dao = new OrderDAO();
    public void addOrder(Scanner sc) {
        try {
            System.out.print("Customer Name: ");
            String name = sc.next();
            PurchaseOrder order = new PurchaseOrder();
            order.setCustomerName(name);
            order.setOrderDate(new java.sql.Date(System.currentTimeMillis()));
            dao.insertOrder(order);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewOrders() {}
    public void updateOrder(Scanner sc) {}
    public void deleteOrder(Scanner sc) {}
}
