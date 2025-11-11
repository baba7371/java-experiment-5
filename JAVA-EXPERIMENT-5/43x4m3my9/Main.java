import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee by ID");
            System.out.println("3. Remove Employee by ID");
            System.out.println("4. Search Employee by ID");
            System.out.println("5. Display All Employees");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter a number:");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID, Name, Salary: ");
                    int id = sc.nextInt();
                    String name = sc.next();
                    double salary = sc.nextDouble();

                    if (id < 0 || id > 1000) {
                        System.out.println("Invalid ID. Must be between 0 and 1000.");
                        break;
                    }
                    if (salary < 0) {
                        System.out.println("Invalid Salary. Must be non-negative.");
                        break;
                    }
                    if (name.trim().isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    boolean duplicate = false;
                    for (Employee emp : employees) {
                        if (emp.id == id) {
                            duplicate = true;
                            break;
                        }
                    }
                    if (duplicate) {
                        System.out.println("Employee with this ID already exists.");
                    } else {
                        employees.add(new Employee(id, name, salary));
                        System.out.println("Employee added successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter ID, New Name, New Salary: ");
                    int updateId = sc.nextInt();
                    String newName = sc.next();
                    double newSalary = sc.nextDouble();

                    boolean updated = false;
                    for (Employee emp : employees) {
                        if (emp.id == updateId) {
                            emp.name = newName;
                            emp.salary = newSalary;
                            System.out.println("Employee updated successfully.");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    Employee toRemove = null;

                    for (Employee emp : employees) {
                        if (emp.id == removeId) {
                            toRemove = emp;
                            break;
                        }
                    }
                    if (toRemove != null) {
                        employees.remove(toRemove);
                        System.out.println("Employee removed successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;
                    for (Employee emp : employees) {
                        if (emp.id == searchId) {
                            System.out.println("Employee found: " + emp);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 5:
                    if (employees.isEmpty()) {
                        System.out.println("No employees to display.");
                    } else {
                        for (Employee emp : employees) {
                            System.out.println(emp);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
