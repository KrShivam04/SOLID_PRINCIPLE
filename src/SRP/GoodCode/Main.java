package SRP.GoodCode;

public class Main {

    public static void main(String[] args) {
        Employee emp = new Employee("Shivam", 30000, 45);

        // calculating the salary of employee
        CalculateSalary cs = new CalculateSalary();
        double salary = cs.calculateSalary(emp);
        System.out.println("Monthly salary of Employee is : " + salary);

        // save employee to file
        SaveToFile sf = new SaveToFile();
        sf.saveToFile(emp, cs);

        // printing employee detail
        PrintEmployeeDetail pd = new PrintEmployeeDetail();
        pd.printEmployee(emp, cs);

    }

}
