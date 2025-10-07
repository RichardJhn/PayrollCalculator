package com.pluralsight;

public class Employee {
    int employeeID;
    String name;
    float hoursWorked;
    double payRate;
    public Employee(int employeeID, String name, float hoursWorked, double payRate){
        this.employeeID = employeeID;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
    }


    int getEmployeeID(){
        return employeeID;
    }
    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }
    String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    float getHoursWorked(){
        return hoursWorked;
    }
    public void setHoursWorked(int hoursWorked){
        this.hoursWorked = hoursWorked;
    }
    double getPayRate(){
        return payRate;
    }
    public void setPayRate(int payRate){
        this.payRate = payRate;
    }
    public double getGrossPay(){
        if( hoursWorked > 40){
            return ( 40 * payRate + (hoursWorked - 40) * payRate *1.5);
        }
        else {
            return hoursWorked * payRate;
        }
    }
}
