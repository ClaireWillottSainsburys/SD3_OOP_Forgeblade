package com.code;

import java.util.ArrayList;
import java.util.List;

public class OrderManagement {
    // Decorative header for all order reports in terminal
    private static final String ORDER_HEADER = 
        "╔══════════════════════════════════════════════╗\n" +
        "║          FORGEBLADE PRODUCTIONS              ║\n" +
        "║             Customer Order Report            ║\n" +
        "╚══════════════════════════════════════════════╝";
    private int orderId;
    private String customerName;
    private ArrayList<InventoryItem> itemsOrdered;
    private String orderStatus;
    private boolean customerContacted;

    public OrderManagement(int orderId, String customerName, ArrayList<InventoryItem> itemsOrdered, String orderStatus) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.itemsOrdered = itemsOrdered;
        this.orderStatus = orderStatus;
        this.customerContacted = false;
        updateItemLocations(); // Set initial locations based on status of order instance
    }

    // Update item locations based on current order status
    private void updateItemLocations() {
        String location;
        if ("Pending".equals(orderStatus) || "In Progress".equals(orderStatus)) {
            location = "In Production";
        } else if ("Completed".equals(orderStatus)) {
            location = "Finished Warehouse";
        } else {
            location = "Unknown";
        }
        
        for (InventoryItem item : itemsOrdered) {
            item.setStockLocation(location);
        }
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public ArrayList<InventoryItem> getItemsOrdered() {
        return itemsOrdered;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    // Mark the order as completed and print updated details
    public void completeOrder(List<InventoryItem> currentStock) {
        this.orderStatus = "Completed";
        updateItemLocations(); // Update location of order object to "Finished Warehouse"

        // Show updated inventory in terminal output after order completion using existing InventoryItem method but with extra line of text appended to bottom
        InventoryItem.printCurrentStock(currentStock);
        System.out.println("Updated inventory balance after order completed");        
        
    }

    // Contact customer and update status of order instance
    public void contactCustomer(ManagerWorker manager) {
        boolean contacted = manager.contactClient(this.customerName);
        this.customerContacted = contacted;
        printDetails();
        System.out.println("Customer notification completed by " + manager.getName());
    }

    // Print details of this customer order object
    public void printDetails() {
        System.out.println("\n" + ORDER_HEADER);
        System.out.println("Order ID: " + getOrderId());
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Status: " + getOrderStatus());
        System.out.println("Customer Contacted: " + (customerContacted ? "Yes" : "No"));
        System.out.println("Items:");
        for (InventoryItem item : getItemsOrdered()) {
            System.out.println("  - " + item);
        }
    }
}
