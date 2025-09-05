
package com.kit.purchaseorder.model;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/purchaseorder_db", "root", "root@123");
    }
}
