package com.code;

public class Worker {
    private int workerId;
    private String name;

    public Worker(int workerId, String name) {
        this.workerId = workerId;
        this.name = name;
    }

    public int getWorkerId() {
        return workerId;
    }

    public String getName() {
        return name;
    }

    // Method to print individual worker details
    public void printDetails() {
        System.out.println(workerId + ": " + name);
    }
}
