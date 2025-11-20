package com.rp.application;

import java.util.Scanner;

public class DriverClass {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        InventoryMgmt inventory = new InventoryMgmt();

        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine();

        System.out.print("Enter initial stock: ");
        int initialStock = sc.nextInt();

        inventory.addStock(productId, initialStock);

        InventoryTsk task1 = new InventoryTsk(inventory, productId, 10, "remove");
        InventoryTsk task2 = new InventoryTsk(inventory, productId, 5, "remove");
        InventoryTsk task3 = new InventoryTsk(inventory, productId, 20, "add");

        Thread t1 = new Thread(task1, "Sales-T1");
        Thread t2 = new Thread(task2, "Sales-T2");
        Thread t3 = new Thread(task3, "Add-Thread");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Final stock = " + inventory.getStock(productId));

        sc.close();
	}

}
