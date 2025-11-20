package com.rp.application;

public class InventoryTsk implements Runnable {
	
	private InventoryMgmt inventory;
    private String productId;
    private int quantity;
    private String action;

    public InventoryTsk(InventoryMgmt inv, String productId, int qty, String action) {
        this.inventory = inv;
        this.productId = productId;
        this.quantity = qty;
        this.action = action;
    }

    @Override
    public void run() {
        if (action.equalsIgnoreCase("add")) {
            inventory.addStock(productId, quantity);
        } else if (action.equalsIgnoreCase("remove")) {
            inventory.removeStock(productId, quantity);
        }
    }

}
