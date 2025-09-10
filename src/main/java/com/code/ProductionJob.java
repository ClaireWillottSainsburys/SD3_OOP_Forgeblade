package com.code;

import java.util.ArrayList;

public class ProductionJob {
    // Decorative header for all production job printouts in terminal
    private static final String JOB_HEADER = 
        "╔══════════════════════════════════════════════╗\n" +
        "║          FORGEBLADE PRODUCTIONS              ║\n" +
        "║             Production Job Report            ║\n" +
        "╚══════════════════════════════════════════════╝";
    private int jobId;
    private String description;
    private Timespan duration;
    private ArrayList<Integer> assignedToWorkerID;
    private ArrayList<InventoryItem> materials;
    private String jobStatus;

    public ProductionJob(
        int jobId, 
        String description, 
        Timespan duration, 
        ArrayList<Integer> assignedToWorkerID, 
        ArrayList<InventoryItem> materials, 
        String jobStatus) {

        this.jobId = jobId;
        this.description = description;
        this.duration = duration;
        this.assignedToWorkerID = assignedToWorkerID;
        this.materials = materials;
        this.jobStatus = jobStatus;
    }

    public void addTime(int minutes) {
        this.duration.addMinutes(minutes);
    }

    // Handle manufacturing problem with optional time and/or materials adjustments
    public void handleManufacturingIssue(Integer additionalMinutes, Integer materialSku, String materialName, Integer materialQuantity, String materialLocation, String reason) {
        if (additionalMinutes != null && additionalMinutes > 0) {
            this.duration.addMinutes(additionalMinutes);
        }
        
        if (materialSku != null && materialName != null && materialQuantity != null && materialLocation != null) {
            addMaterials(materialSku, materialName, materialQuantity, materialLocation);
        }
        
        // Print updated job details and reason
        printDetails();
        System.out.println("Job adjusted due to manufacturing issue. Reason: " + reason);
    }

    // Overloaded method: Time adjustment only 
    public void handleManufacturingIssue(int additionalMinutes, String reason) {
        handleManufacturingIssue(additionalMinutes, null, null, null, null, reason);
    }

    // Overloaded method: Materials adjustment only 
    public void handleManufacturingIssue(int materialSku, String materialName, int materialQuantity, String materialLocation, String reason) {
        handleManufacturingIssue(null, materialSku, materialName, materialQuantity, materialLocation, reason);
    }

    public void addMaterials(int sku, String itemName, int quantity, String location) {
        // Check if this SKU already exists in the materials list
        boolean found = false;
        for (InventoryItem item : this.materials) {
            if (item.getSku() == sku) {
                // Update the existing item's quantity
                item.setQuantity(item.getQuantity() + quantity);
                found = true;
                break;
            }
        }
        
        // If the SKU doesn't exist, add it as a new item
        if (!found) {
            InventoryItem newItem = new InventoryItem(sku, itemName, quantity, location);
            this.materials.add(newItem);
        }
    }

    // Getters and setters
        public int getJobId() {
            return jobId;
        }

        public String getDescription() {
            return description;
        }

        public Timespan getDuration() {
            return duration;
        }

        public ArrayList<Integer> getAssignedToWorkerID() {
            return assignedToWorkerID;
        }

        public ArrayList<InventoryItem> getMaterials() {
            return materials;
        }

        public String getJobStatus() {
            return jobStatus;
        }

        // Print details of this production job in terminal with header
        public void printDetails() {
            System.out.println("\n" + JOB_HEADER);
            System.out.println("Job ID: " + getJobId());
            System.out.println("Description: " + getDescription());
            System.out.println("Duration: " + getDuration());
            System.out.println("Assigned Workers: " + getAssignedToWorkerID());
            System.out.println("Materials:");
            for (InventoryItem item : getMaterials()) {
                System.out.println("  - " + item);
            }
            System.out.println("Status: " + getJobStatus());
        }
}
