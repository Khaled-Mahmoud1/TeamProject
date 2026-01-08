package EmployeeManagementSystem;

public class PartTimeEmployee extends Employee {

    private final int hoursWorked;
    private final double hourlyRate;

    public PartTimeEmployee(int id, String name, int hoursWorked, double hourlyRate) {
        super(id, name, 0);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String toString() {
        return "PartTimeEmployee {" +
                "ID=" + getId() +
                ", Name='" + getName() + '\'' +
                ", HoursWorked=" + hoursWorked +
                ", HourlyRate=" + hourlyRate +
                ", Salary=" + calculateSalary() +
                '}';
    }

}

