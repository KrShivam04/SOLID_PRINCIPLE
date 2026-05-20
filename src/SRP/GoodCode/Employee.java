package SRP.GoodCode;

public class Employee {

    private String name;
    private double salary;
    private int hoursWorked;

    public Employee(String name, double salary, int hoursWorked)
    {
        this.name = name;
        this.salary = salary;
        this.hoursWorked = hoursWorked;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public int getHoursWorked() {
        return hoursWorked;
    }
    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

}
