package com.code;

public class ProductionWorker extends Worker {
    // Decorative header for production worker reports
    private static final String WORKER_HEADER = 
        "╔══════════════════════════════════════════════╗\n" +
        "║          FORGEBLADE PRODUCTIONS              ║\n" +
        "║            Production Workers Report         ║\n" +
        "╚══════════════════════════════════════════════╝";
    public ProductionWorker(int workerId, String name) {
        super(workerId, name);
    }

    // Static method to print list of production workers
    public static void printProductionWorkers(ProductionWorker... workers) {
        System.out.println("\n" + WORKER_HEADER);
        for (ProductionWorker worker : workers) {
            worker.printDetails();
        }
    }
}
