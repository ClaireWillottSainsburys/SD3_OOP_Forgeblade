package com.code;

import java.util.List;

public class InventoryItem {
    // Decorative header for stock reports in terminal
    private static final String STOCK_HEADER = 
        "╔══════════════════════════════════════════════╗\n" +
        "║          FORGEBLADE PRODUCTIONS              ║\n" +
        "║              Stock Inventory Report          ║\n" +
        "╚══════════════════════════════════════════════╝";
    private int sku;
    private String name;
    private int quantity;
    private String stockLocation;

    public InventoryItem(int sku, String name, int quantity, String stockLocation) {
        this.sku = sku;
        this.name = name;
        this.quantity = quantity;
        this.stockLocation = stockLocation;
    }

    //getters and setters
    public int getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStockLocation() {
        return stockLocation;
    }

    public void setStockLocation(String stockLocation) {
        this.stockLocation = stockLocation;
    }

    // Class method to update stock levels by removing the quantities of the items allocated to a production job object
    public static void updateMaterials(List<InventoryItem> stock, List<InventoryItem> toRemove) {
        for (InventoryItem removeItem : toRemove) {
            for (InventoryItem stockItem : stock) {
                if (stockItem.getSku() == removeItem.getSku()) {
                    int newQty = stockItem.getQuantity() - removeItem.getQuantity();
                    stockItem.setQuantity(Math.max(newQty, 0));
                }
            }
        }
    }

    // Static method to print current stock list with header to terminal
    public static void printCurrentStock(List<InventoryItem> stockList) {
        System.out.println("\n" + STOCK_HEADER);
        for (InventoryItem item : stockList) {
            System.out.println(item.toString());
        }
    }

    @Override
    public String toString() {
        return name + " (SKU: " + sku + ", Qty: " + quantity + ", Location: " + stockLocation + ")";
    }
}
