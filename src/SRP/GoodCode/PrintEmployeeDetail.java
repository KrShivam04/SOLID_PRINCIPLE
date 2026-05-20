package SRP.GoodCode;

public class PrintEmployeeDetail {

    public void printEmployee(Employee emp, CalculateSalary calculateSalary)
    {
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
        System.out.println("Hours Worked: " + emp.getHoursWorked());
        System.out.println("Current Month Salary : " + calculateSalary.calculateSalary(emp));
    }

}
