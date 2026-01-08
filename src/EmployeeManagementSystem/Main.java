package EmployeeManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Full Time Employee");
            System.out.println("2. Add Part Time Employee");
            System.out.println("3. Add Freelancer");
            System.out.println("4. Display All Employees");
            System.out.println("5. Search Employee by ID");
            System.out.println("6. Delete Employee by ID");
            System.out.println("7. Display Payments (Interface)");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            System.out.println("====================================");

            switch (choice) {

                // ===============================
                // 1. Add Full Time Employee
                case 1: {
                    System.out.print("ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    if (isIdExists(employees, id)) {
                        System.out.println("Employee ID already exists.");
                        break;
                    }

                    System.out.print("Name: ");
                    String name = input.nextLine();

                    System.out.print("Base Salary: ");
                    double baseSalary = input.nextDouble();

                    System.out.print("Bonus: ");
                    double bonus = input.nextDouble();

                    employees.add(new FullTimeEmployee(id, name, baseSalary, bonus));

                    System.out.println("Full Time Employee added successfully.");
                    break;
                }

                // ===============================
                // 2. Add Part Time Employee
                case 2: {
                    System.out.print("ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    if (isIdExists(employees, id)) {
                        System.out.println("Employee ID already exists.");
                        break;
                    }

                    System.out.print("Name: ");
                    String name = input.nextLine();

                    System.out.print("Hours Worked: ");
                    int hours = input.nextInt();

                    System.out.print("Hourly Rate: ");
                    double rate = input.nextDouble();

                    employees.add(new PartTimeEmployee(id, name, hours, rate));

                    System.out.println("Part Time Employee added successfully.");
                    break;
                }

                // ===============================
                // 3. Add Freelancer
                case 3: {
                    System.out.print("ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    if (isIdExists(employees, id)) {
                        System.out.println("Employee ID already exists.");
                        break;
                    }

                    System.out.print("Name: ");
                    String name = input.nextLine();

                    System.out.print("Projects Count: ");
                    int projects = input.nextInt();

                    System.out.print("Payment Per Project: ");
                    double payment = input.nextDouble();

                    employees.add(new Freelancer(id, name, projects, payment));

                    System.out.println("Freelancer added successfully.");
                    break;
                }

                // ===============================
                // 4. Display All Employees
                case 4:
                    if (employees.isEmpty()) {
                        System.out.println("No employees found.");
                    } else {
                        for (Employee e : employees) {
                            System.out.println("Employee Type: " + e.getClass().getSimpleName());
                            e.displayInfo();
                            System.out.println("====================================");
                        }
                    }
                    break;

                // ===============================
                // 5. Search Employee by ID
                case 5: {
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = input.nextInt();
                    boolean found = false;

                    for (Employee e : employees) {
                        if (e.getId() == searchId) {
                            System.out.println("Employee Type: " + e.getClass().getSimpleName());
                            e.displayInfo();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee not found.");
                    }
                    break;
                }

                // ===============================
                // 6. Delete Employee by ID
                case 6: {
                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId = input.nextInt();
                    boolean removed = false;

                    for (int i = 0; i < employees.size(); i++) {
                        if (employees.get(i).getId() == deleteId) {
                            employees.remove(i);
                            removed = true;
                            System.out.println("Employee deleted successfully.");
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Employee not found.");
                    }
                    break;
                }

                // ===============================
                // 7. Display Payments (Interface usage)
                case 7:
                    if (employees.isEmpty()) {
                        System.out.println("No employees found!");
                    } else {
                        for (Payable p : employees) {
                            System.out.println("Payment = " + p.getPayment());
                        }
                    }
                    break;

                // ===============================
                // 8. Exit
                case 8:
                    System.out.println("Exiting system... Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        input.close();
    }

    // ===============================
    //  Check ID existence
    private static boolean isIdExists(ArrayList<Employee> employees, int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
