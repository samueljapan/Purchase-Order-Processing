
package com.kit.purchaseorder.view;
import com.kit.purchaseorder.controller.OrderController;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderController controller = new OrderController();
        while (true) {
            System.out.println("1. Add Order\n2. View Orders\n3. Update Order\n4. Delete Order\n5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> controller.addOrder(sc);
                case 2 -> controller.viewOrders();
                case 3 -> controller.updateOrder(sc);
                case 4 -> controller.deleteOrder(sc);
                case 5 -> System.exit(0);
            }
        }
    }
}
