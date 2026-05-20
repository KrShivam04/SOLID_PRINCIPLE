package SRP.BadCode;
import java.io.FileWriter;
import java.io.IOException;

public class Employee {

    private String name;
    private double salary;
    private int hoursWorked;

    public Employee(String name, double salary, int hoursWorked) {
        this.name = name;
        this.salary = salary;
        this.hoursWorked = hoursWorked;
    }

    // Responsibility 1: Calculate Salary
    public double calculateSalary() {
        if (hoursWorked > 40) {
            return salary + (hoursWorked - 40) * 500;
        }
        return salary;
    }

    // Responsibility 2: Save employee data to file
    public void saveToFile() {
        try {
            FileWriter writer = new FileWriter("employee.txt", true);

            writer.write(
                    "Name: " + name +
                            ", Salary: " + calculateSalary() +
                            ", Hours Worked: " + hoursWorked + "\n"
            );

            writer.close();

            System.out.println("Employee saved to file.");

        } catch (IOException e) {
            System.out.println("Error while saving file.");
        }
    }

    // Responsibility 3: Print employee details
    public void printEmployeeReport() {
        System.out.println("------ EMPLOYEE REPORT ------");
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
        System.out.println("Hours Worked: " + hoursWorked);
    }

    public static void main(String[] args) {

        Employee emp = new Employee("Shivam", 30000, 45);

        emp.printEmployeeReport();

        emp.saveToFile();
    }
}