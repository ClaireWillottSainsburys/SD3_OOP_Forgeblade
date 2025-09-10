package com.code;

import java.util.ArrayList;

public class App {

    // Create example inventory materials used in production jobs:
    public static void main(String[] args) {
        ArrayList<InventoryItem> stock = new ArrayList<>();
        stock.add(new InventoryItem(1001, "Metal Sheet", 50, "A1"));
        stock.add(new InventoryItem(1002, "Metal Rod", 30, "A2"));
        stock.add(new InventoryItem(1003, "Metal Wire", 100, "A3"));
        stock.add(new InventoryItem(1004, "Welding Metal", 200, "A4"));
        stock.add(new InventoryItem(1005, "Screws", 20, "A5"));

        InventoryItem.printCurrentStock(stock);

        // Create two example production workers and print to terminal to confirm
        ProductionWorker worker1 = new ProductionWorker(1, "Alice Surname");
        ProductionWorker worker2 = new ProductionWorker(2, "Bob Surname");

        ProductionWorker.printProductionWorkers(worker1, worker2);

        // Create three manager workers, Brad for Production and, Sue and Rebecca for Administration and print to termiunal to confirm
        ManagerWorker manager1 = new ManagerWorker(3, "Sue Surname", "Production");
        ManagerWorker manager2 = new ManagerWorker(4, "Brad Surname", "Administration");
        ManagerWorker manager3 = new ManagerWorker(5, "Rebecca Drabble", "Administration");

        ManagerWorker.printManagerWorkers(manager1, manager2, manager3);

        //Create attributes and assign values to variables to put into a production job
        
        ArrayList<Integer> assignedWorkers = new ArrayList<>(); // List of worker IDs to be assigned to the job
        assignedWorkers.add(worker1.getWorkerId());
        assignedWorkers.add(worker2.getWorkerId());

        Timespan jobDuration = new Timespan(120); // Time job expected to take, 2 hours

        ArrayList<InventoryItem> jobMaterials = new ArrayList<>(); // List of materials needed for the job
        jobMaterials.add(new InventoryItem(1001, "Metal Sheet", 50, "A1"));
        jobMaterials.add(new InventoryItem(1004, "Welding Metal", 200, "A4"));

        int jobId = 1; // job ID, read from DB?

        String jobDescription = "Manufacture metal Widget"; // Example description of job, read from DB?

        String jobStatus = "In Progress"; // starting status for job. Pick from list in DB?

        // Instantiate a production job using the attributes created above
        ProductionJob job = new ProductionJob(jobId, jobDescription, jobDuration, assignedWorkers, jobMaterials, jobStatus);

        // Get manager approval for the production job from Production manager
        manager1.approveJob(job);

        // Print confirmation and details of the production job
        job.printDetails();

        // Simulate damage in manufacture and increase job time by 30 mins and add extra materials
        job.handleManufacturingIssue(30, 1001, "Steel Sheet", 2, "A1", "Damaged parts during welding process");

        // Simulate equipment delay to increase time only
        job.handleManufacturingIssue(15, "machine fix required");

        // Create attributes and assign values for a customer order
        int orderId = 100001; // order ID, read from DB?
        String customerName = "Blade Buyers United";
        ArrayList<InventoryItem> orderItems = new ArrayList<>(); // What the customer actually ordered
        orderItems.add(new InventoryItem(2001, "Metal Widget", 1, "Finished Warehouse")); // The finished product
        String orderStatus = "Pending";

        // Instantiate a customer order using the attributes created above
        OrderManagement order = new OrderManagement(orderId, customerName, orderItems, orderStatus);

        // Print confirmation and details of the customer order
        order.printDetails();

        // Process the stock level changebased on materials used in production job
        InventoryItem.updateMaterials(stock, job.getMaterials());
        
        // Complete the order with current stock information
        order.completeOrder(stock);

        // Change of contact status after contacting the customer using an administration worker
        order.contactCustomer(manager3);

    }
}
