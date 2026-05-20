package SRP.GoodCode;

import java.io.FileWriter;
import java.io.IOException;

public class SaveToFile {

    public void saveToFile(Employee emp, CalculateSalary calculateSalary)
    {
        try {
            FileWriter writer = new FileWriter("employee.txt", true);

            writer.write(
                    "Name: " + emp.getName() + "\n" +
                            ", Salary: " + calculateSalary.calculateSalary(emp) +
                            ", Hours Worked: " + emp.getHoursWorked() + "\n"
            );

            writer.close();

            System.out.println("Employee saved to file.");

        } catch (IOException e) {
            System.out.println("Error while saving file.");
        }
    }

}
