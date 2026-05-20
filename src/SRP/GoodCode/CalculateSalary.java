package SRP.GoodCode;

public class CalculateSalary {

    public double calculateSalary(Employee emp)
    {
        if (emp.getHoursWorked() > 40 )
        {
            return emp.getSalary() + (emp.getHoursWorked() - 40) * 500;
        }
        return  emp.getSalary() * 10;
    }

}
