package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        int bobSalary = 120000;
        int garySalary = 150000;
        int highestSalary = Math.max(bobSalary, garySalary);
        System.out.println("1) The highest Salary is $" + highestSalary);

        int carPrice = 40000;
        int truckPrice = 70000;
        System.out.println("2) The smallest price is $" + Math.min(carPrice, truckPrice));

        double radius = 7.25F;
        System.out.println("3) The Area = " + 3.14159265359 *Math.pow(radius,2));

        double var = 5.0;
        System.out.println("4) The square root is " + Math.sqrt(var));

        double x1 = 5.0;
        double y1 = 10.0;
        double x2 = 85.0;
        double y2 = 50.0;
        double distance = Math.sqrt(Math.pow(x2 - x1,2) + Math.pow(y2 - y1,2));
        System.out.println("5) The distance is " + distance);

        double absVar = -3.8;
        System.out.println("6) The absolute value of " + absVar + " is " + Math.abs(absVar));

        System.out.println("7) The random number is " + Math.random());

        int givenDays = 24;
        int hrsPerDay = 24;
        int minsPerHr = 60;

        int minsPerDay = minsPerHr * hrsPerDay;
        int minsGivenDay = minsPerDay * givenDays;
        System.out.println("8) There are " + minsGivenDay + " minutes in " + givenDays + " days.");






    }

}
