
package com.kit.purchaseorder.model.dao;
import com.kit.purchaseorder.model.*;
import java.sql.*;
import java.util.*;
public class OrderDAO {
    public void insertOrder(PurchaseOrder order) throws Exception {
        try (Connection con = DBConnection.getConnection()) {
            String insertOrder = "INSERT INTO purchase_order (customer_name, order_date) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(insertOrder, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, order.getCustomerName());
            ps.setDate(2, new java.sql.Date(order.getOrderDate().getTime()));
            ps.executeUpdate();
        }
    }
}
