package com.code;

public class ManagerWorker extends Worker {
    // Decorative header for manager worker reports in terminal
    private static final String MANAGER_HEADER = 
        "╔══════════════════════════════════════════════╗\n" +
        "║          FORGEBLADE PRODUCTIONS              ║\n" +
        "║             Manager Workers Report           ║\n" +
        "╚══════════════════════════════════════════════╝";
    private String department; // "Production" or "Administration"

    public ManagerWorker(int workerId, String name, String department) {
        super(workerId, name);
        setDepartment(department);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (!"Production".equals(department) && !"Administration".equals(department)) {
            throw new IllegalArgumentException("Department must be 'Production' or 'Administration'");
        }
        this.department = department;
    }

    public boolean contactClient(String clientName) {
        // Used by the contactClient() method in OrderManagement to ensure that an order has been set up correctly (customer name not null/empty)
        return clientName != null && !clientName.isEmpty();
    }

    public boolean approveJob(ProductionJob job) {
        // Decorative header for job approval
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║          FORGEBLADE PRODUCTIONS              ║");
        System.out.println("║             Job Approval Report             ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        
        // Manager approval logic
        boolean approved = job != null && !"Finished".equals(job.getJobStatus());
        
        if (approved) {
            System.out.println("Production job " + job.getJobId() + " approved by " + this.getName());
        } else {
            System.out.println("Production job could not be approved by " + this.getName());
        }
        
        return approved;
    }

    // Override standard printDetails method to include department in Worker's report
    @Override
    public void printDetails() {
        System.out.println(getWorkerId() + ": " + getName() + " (" + department + ")");
    }

    // Static method to print list of manager workers with header
    public static void printManagerWorkers(ManagerWorker... managers) {
        System.out.println("\n" + MANAGER_HEADER);
        for (ManagerWorker manager : managers) {
            manager.printDetails();
        }
    }
}
