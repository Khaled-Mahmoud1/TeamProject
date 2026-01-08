package EmployeeManagementSystem;

public class FullTimeEmployee extends Employee {

    private final double bonus;

    public FullTimeEmployee(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }

    @Override
    public String toString() {
        return "FullTimeEmployee {" +
                "ID=" + getId() +
                ", Name='" + getName() + '\'' +
                ", BaseSalary=" + baseSalary +
                ", Bonus=" + bonus +
                ", Salary=" + calculateSalary() +
                '}';
    }

}

