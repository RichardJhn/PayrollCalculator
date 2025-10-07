package com.pluralsight;

public class Employee {
    int employeeID = Integer.parseInt(parts[1]);
    String name = part[2];
    int hoursWorked = part[3];
    int payRate = part[4];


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
    int getHoursWorked(){
        return hoursWorked;
    }
    public void setHoursWorked(int hoursWorked){
        this.hoursWorked = hoursWorked;
    }
    int getPayRate(){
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
