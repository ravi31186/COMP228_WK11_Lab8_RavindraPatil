package com.rp.application;

import java.util.HashMap;
import java.util.Map;

public class InventoryMgmt {
	
	private Map<String, Integer> inventory = new HashMap<>();

    public synchronized void addStock(String productId, int qty) {

        int current = 0;

        if (inventory.containsKey(productId)) {
            current = inventory.get(productId);
        }

        inventory.put(productId, current + qty);
        
        System.out.println("==========================");
        System.out.println(Thread.currentThread().getName() + " added qty " + qty + " total => " + (current + qty));
    }

    public synchronized boolean removeStock(String productId, int qty) {

        int current = 0;

        if (inventory.containsKey(productId)) {
            current = inventory.get(productId);
        }

        if (current < qty) {
            System.out.println(Thread.currentThread().getName() + " not enough stock");
            return false;
        }

        inventory.put(productId, current - qty);

        System.out.println("==========================");
        System.out.println("Thread Name => " + Thread.currentThread().getName() + " removed qty " + qty + " total => " + (current - qty));
        return true;
    }

    public synchronized int getStock(String productId) {

        if (inventory.containsKey(productId)) {
            return inventory.get(productId);
        }

        return 0;
    }

}
