package com.pluralsight;
import java.io.*;

public class PayrollCalculator {
    public static void main(String[] args) {
        Employee e = new Employee(1, "john", 90, 42);
        System.out.println(e.getGrossPay());
        System.out.printf("");
        try {
            FileReader fileReader = new FileReader("poem.txt");
            BufferedReader bufReader = new BufferedReader(fileReader);
            FileWriter fileWriter = new FileWriter();
            String input;
            while((input = bufReader.readLine()) != null){
                Employee emp = makeEmployeeForCode(input);
                displayEmployee(emp);
            }
        } catch (Exception emp) {
            System.out.println("There was an error!");

        }
    }

    public static Employee makeEmployeeForCode(String code) {
        String[] parts = code.split("\\|");
        int employeeID = Integer.parseInt(parts[0]);
        String name = parts[1];
        float hoursWorked = Float.parseFloat(parts[2]);
        double payRate = Double.parseDouble(parts[3]);

        return new Employee(employeeID, name, hoursWorked, payRate);
    }
    public static void displayEmployee(Employee e){
        System.out.printf("%d %s worked %.1f hours at a rate of $%.2f and earned $%.2f\n",e.getEmployeeID(), e.getName(),e.getHoursWorked(),e.getPayRate(),e.getGrossPay());
    }
}
