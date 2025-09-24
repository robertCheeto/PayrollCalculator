package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String userName;
        float payRate;
        float hoursWorked;

        System.out.println("Welcome to The Company Payroll Calculator! \n");
        System.out.print("Please enter your name: ");
        userName = keyboard.nextLine();

        System.out.print("Please enter the amount of hours you worked: ");
        hoursWorked = keyboard.nextFloat();
        keyboard.nextLine();

        System.out.print("Please enter your hourly pay rate: ");
        payRate = keyboard.nextFloat();
        keyboard.nextLine();

        float salary = payRate * hoursWorked;
        System.out.printf("\nHello %s, you worked %.2f Hours at a rate of $%,.2f dollars an hour. You made $%.2f this week!", userName, hoursWorked, payRate, salary);



    }
}
