package EmployeeManagementSystem;

public abstract class Employee implements Payable {

    private final int id;
    private final String name;
    protected double baseSalary;

    public Employee(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Encapsulation (Getters)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // Abstract Method
    public abstract double calculateSalary();

    @Override
    public double getPayment() {
        return calculateSalary();
    }

    public void displayInfo() {
        System.out.println(this);
    }

}
