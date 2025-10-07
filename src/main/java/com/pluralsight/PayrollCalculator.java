package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileReader;

public class PayrollCalculator {
    public static void main(String[] args) {
        Employee e = new Employee(1, "john", 90, 42);
        System.out.println(e.getGrossPay());
        System.out.printf("");
        try {
            FileReader fileReader = new FileReader("poem.txt");
            BufferedReader bufReader = new BufferedReader(fileReader);
        }
        catch (Exception e){
            System.out.println("There was an error!");

        }
    }
}
