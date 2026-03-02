/**
 * Program Name: DisplayResult
 * Purpose: Display student result details
 */
public class DisplayResult {

    public static void main(String[] args) {

        // Declare and initialize variables
        String studentName = "Sam";
        int rollNumber = 1;
        double percentMarks = 99.99;
        char result = 'P';

        // Display result
        System.out.println("Displaying Result:\n" +
                studentName + " with Roll Number " + rollNumber +
                " has scored " + percentMarks +
                "% Marks and Result is " + result);
    }
}
/**
 * Program Name: TravelComputation
 * Purpose: Compute total distance and travel time
 */
public class TravelComputation {

    public static void main(String[] args) {

        // Traveler name
        String travelerName = "Eric";

        // Cities
        String fromCity = "Chennai";
        String viaCity = "Vellore";
        String toCity = "Bangalore";

        // Distances
        double distanceFromToVia = 156.6;
        double distanceViaToFinalCity = 211.8;

        // Time in minutes
        int timeFromToVia = 4 * 60 + 4;
        int timeViaToFinalCity = 4 * 60 + 25;

        // Total calculations
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Display result
        System.out.println("The Total Distance travelled by " + travelerName +
                " from " + fromCity + " to " + toCity + " via " + viaCity +
                " is " + totalDistance + " km and the Total Time taken is " +
                totalTime + " minutes.");
    }
}
/**
 * Program Name: SalaryIncrement
 * Purpose: Calculate 10% salary increment
 */
public class SalaryIncrement {

    public static void main(String[] args) {

        int salary = 100000;
        int annualSalary = 1000000;

        // Calculate 10% increment
        int increment = salary * 10 / 100;
        salary = salary + increment;

        // Display results
        System.out.println("Annual Salary: " + annualSalary);
        System.out.println("Increment = " + increment +
                " New Salary = " + salary);

        System.out.println("Old Salary = " + (salary - increment) +
                "\nIncrement = " + increment +
                "\nNew Salary = " + salary);
    }
}
/**
 * Program Name: TypeConversionExample
 * Purpose: Demonstrate implicit and explicit conversion
 */
public class TypeConversionExample {

    public static void main(String[] args) {

        // Incorrect computation
        double halfLitre = 500 / 1000;
        System.out.println("Incorrect Value: " + halfLitre + " L");

        // Correct computation using explicit conversion
        halfLitre = (double) 500 / (double) 1000;
        System.out.println("Correct Value: " + halfLitre + " L");
    }
}
import java.util.Scanner;

/**
 * Program Name: ContactDetails
 * Purpose: Take user input and display contact details
 */
public class ContactDetails {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declare variables
        String name, email, phone;
        int age;
        double height;

        // Take input
        System.out.print("Enter your name: ");
        name = input.nextLine();

        System.out.print("Enter your email: ");
        email = input.nextLine();

        System.out.print("Enter your phone number: ");
        phone = input.nextLine();

        System.out.print("Enter your age: ");
        age = input.nextInt();

        System.out.print("Enter your height: ");
        height = input.nextDouble();

        // Display output
        System.out.println("\nUser Contact Details:");
        System.out.println("Name: " + name +
                ", Email: " + email +
                ", Phone: " + phone +
                ", Age: " + age +
                ", Height: " + height);

        input.close();
    }
}
class HarryAge {
    public static void main(String[] args) {

        String name = "Harry";
        int birthYear = 2000;
        int currentYear = 2024;

        int age = currentYear - birthYear;

        System.out.println(name + "'s age in " + currentYear + " is " + age);
    }
}
class AveragePCM {
    public static void main(String[] args) {

        String name = "Sam";
        int maths = 94, physics = 95, chemistry = 96;

        double average = (maths + physics + chemistry) / 3.0;

        System.out.println(name + "'s average mark in PCM is " + average);
    }
}
class KmToMiles {
    public static void main(String[] args) {

        double km = 10.8;
        double conversionFactor = 1.6;

        double miles = km / conversionFactor;

        System.out.println("The distance " + km + " km in miles is " + miles);
    }
}
class ProfitCalculation {
    public static void main(String[] args) {

        double costPrice = 129;
        double sellingPrice = 191;

        double profit = sellingPrice - costPrice;
        double profitPercent = (profit / costPrice) * 100;

        System.out.println("The Cost Price is INR " + costPrice +
                " and Selling Price is INR " + sellingPrice +
                "\nThe Profit is INR " + profit +
                " and the Profit Percentage is " + profitPercent + "%");
    }
}
class DividePens {
    public static void main(String[] args) {

        int totalPens = 14;
        int students = 3;

        int pensPerStudent = totalPens / students;
        int remainingPens = totalPens % students;

        System.out.println("The Pen Per Student is " + pensPerStudent +
                " and the remaining pen not distributed is " + remainingPens);
    }
}
class DiscountCalculation {
    public static void main(String[] args) {

        double fee = 125000;
        double discountPercent = 10;

        double discount = fee * discountPercent / 100;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " + finalFee);
    }
}
class EarthVolume {
    public static void main(String[] args) {

        double radiusKm = 6378;
        double pi = Math.PI;

        double volumeKm = (4.0 / 3) * pi * Math.pow(radiusKm, 3);

        double kmToMiles = 1.6;
        double radiusMiles = radiusKm / kmToMiles;

        double volumeMiles = (4.0 / 3) * pi * Math.pow(radiusMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is " +
                volumeKm + " and cubic miles is " + volumeMiles);
    }
}
import java.util.Scanner;

class KmToMilesInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double km;
        double conversionFactor = 1.6;

        System.out.print("Enter distance in km: ");
        km = input.nextDouble();

        double miles = km / conversionFactor;

        System.out.println("The total miles is " + miles +
                " mile for the given " + km + " km");

        input.close();
    }
}
import java.util.Scanner;

class DiscountInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double fee, discountPercent;

        System.out.print("Enter Course Fee: ");
        fee = input.nextDouble();

        System.out.print("Enter Discount Percent: ");
        discountPercent = input.nextDouble();

        double discount = fee * discountPercent / 100;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " + finalFee);

        input.close();
    }
}
import java.util.Scanner;

class HeightConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double cm;

        System.out.print("Enter height in centimeters: ");
        cm = input.nextDouble();

        double totalInches = cm / 2.54;
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        System.out.println("Your Height in cm is " + cm +
                " while in feet is " + feet +
                " and inches is " + inches);

        input.close();
    }
}
import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double number1, number2;

        System.out.print("Enter first number: ");
        number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        number2 = input.nextDouble();

        double add = number1 + number2;
        double sub = number1 - number2;
        double mul = number1 * number2;
        double div = number1 / number2;

        System.out.println("Addition: " + add);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " + mul);
        System.out.println("Division: " + div);
    }
}
import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double base, height;

        System.out.print("Enter base (cm): ");
        base = input.nextDouble();

        System.out.print("Enter height (cm): ");
        height = input.nextDouble();

        double areaCm = 0.5 * base * height;
        double areaIn = areaCm / (2.54 * 2.54);

        System.out.println("Area in sq cm: " + areaCm);
        System.out.println("Area in sq in: " + areaIn);
    }
}
import java.util.Scanner;

class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double perimeter;

        System.out.print("Enter perimeter: ");
        perimeter = input.nextDouble();

        double side = perimeter / 4;

        System.out.println("Side length: " + side);
    }
}
import java.util.Scanner;

class DistanceConvert {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double feet;

        System.out.print("Enter distance in feet: ");
        feet = input.nextDouble();

        double yards = feet / 3;
        double miles = yards / 1760;

        System.out.println("Distance in yards: " + yards);
        System.out.println("Distance in miles: " + miles);
    }
}
import java.util.Scanner;

class PurchasePrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double unitPrice;
        int quantity;

        System.out.print("Enter unit price: ");
        unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = input.nextInt();

        double total = unitPrice * quantity;

        System.out.println("Total purchase price is INR " + total);
    }
}
import java.util.Scanner;

class QuotientRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number1, number2;

        System.out.print("Enter first number: ");
        number1 = input.nextInt();

        System.out.print("Enter second number: ");
        number2 = input.nextInt();

        int quotient = number1 / number2;
        int remainder = number1 % number2;

        System.out.println("Quotient: " + quotient);
        System.out.println("Remainder: " + remainder);
    }
}
import java.util.Scanner;

class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a, b, c;

        System.out.print("Enter a: ");
        a = input.nextInt();

        System.out.print("Enter b: ");
        b = input.nextInt();

        System.out.print("Enter c: ");
        c = input.nextInt();

        int result1 = a + b * c;
        int result2 = a * b + c;
        int result3 = c + a / b;
        int result4 = a % b + c;

        System.out.println("Results: " + result1 + ", " + result2 + ", " + result3 + ", " + result4);
    }
}
import java.util.Scanner;

class DoubleOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double a, b, c;

        System.out.print("Enter a: ");
        a = input.nextDouble();

        System.out.print("Enter b: ");
        b = input.nextDouble();

        System.out.print("Enter c: ");
        c = input.nextDouble();

        double result1 = a + b * c;
        double result2 = a * b + c;
        double result3 = c + a / b;
        double result4 = a % b + c;

        System.out.println("Results: " + result1 + ", " + result2 + ", " + result3 + ", " + result4);
    }
}
import java.util.Scanner;

class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius;
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println(celsius + " Celsius is " + fahrenheit + " Fahrenheit");
    }
}
import java.util.Scanner;

class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double fahrenheit;
        System.out.print("Enter temperature in Fahrenheit: ");
        fahrenheit = input.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;

        System.out.println(fahrenheit + " Fahrenheit is " + celsius + " Celsius");
    }
}
import java.util.Scanner;

class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double salary, bonus;

        System.out.print("Enter salary: ");
        salary = input.nextDouble();

        System.out.print("Enter bonus: ");
        bonus = input.nextDouble();

        double income = salary + bonus;

        System.out.println("Salary: INR " + salary);
        System.out.println("Bonus: INR " + bonus);
        System.out.println("Total Income: INR " + income);
    }
}
import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name, fromCity, viaCity, toCity;

        System.out.print("Enter name: ");
        name = input.nextLine();

        System.out.print("From city: ");
        fromCity = input.nextLine();

        System.out.print("Via city: ");
        viaCity = input.nextLine();

        System.out.print("To city: ");
        toCity = input.nextLine();

        double dist1, dist2;
        int time1, time2;

        System.out.print("Distance from " + fromCity + " to " + viaCity + ": ");
        dist1 = input.nextDouble();

        System.out.print("Distance from " + viaCity + " to " + toCity + ": ");
        dist2 = input.nextDouble();

        System.out.print("Time from " + fromCity + " to " + viaCity + " (minutes): ");
        time1 = input.nextInt();

        System.out.print("Time from " + viaCity + " to " + toCity + " (minutes): ");
        time2 = input.nextInt();

        double totalDistance = dist1 + dist2;
        int totalTime = time1 + time2;

        System.out.println("Total Distance travelled by " + name + " from "
                + fromCity + " to " + toCity + " via " + viaCity
                + " is " + totalDistance + " km and Total Time is "
                + totalTime + " minutes");
    }
}
import java.util.Scanner;

class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num1, num2, temp;

        System.out.print("Enter first number: ");
        num1 = input.nextInt();

        System.out.print("Enter second number: ");
        num2 = input.nextInt();

        temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("Swapped numbers: " + num1 + " and " + num2);
    }
}
import java.util.Scanner;

class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double s1, s2, s3;

        System.out.print("Enter side1 (m): ");
        s1 = input.nextDouble();

        System.out.print("Enter side2 (m): ");
        s2 = input.nextDouble();

        System.out.print("Enter side3 (m): ");
        s3 = input.nextDouble();

        double perimeter = s1 + s2 + s3;
        double rounds = 5000 / perimeter;

        System.out.println("Rounds needed to complete 5 km: " + rounds);
    }
}
import java.util.Scanner;

class ChocolatesDivision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int chocolates, children;

        System.out.print("Enter number of chocolates: ");
        chocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        children = input.nextInt();

        int each = chocolates / children;
        int remaining = chocolates % children;

        System.out.println("Each child gets: " + each);
        System.out.println("Remaining chocolates: " + remaining);
    }
}
import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double p, r, t;

        System.out.print("Enter principal: ");
        p = input.nextDouble();

        System.out.print("Enter rate: ");
        r = input.nextDouble();

        System.out.print("Enter time: ");
        t = input.nextDouble();

        double si = p * r * t / 100;

        System.out.println("Simple Interest: " + si);
    }
}
import java.util.Scanner;

class WeightConvert {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pounds;

        System.out.print("Enter weight in pounds: ");
        pounds = input.nextDouble();

        double kg = pounds / 2.2;

        System.out.println("Weight in kg: " + kg);
    }
}
import java.util.Scanner;

class Handshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n;

        System.out.print("Enter number of students: ");
        n = input.nextInt();

        int handshakes = n * (n - 1) / 2;

        System.out.println("Maximum handshakes: " + handshakes);
    }
}
import java.util.Scanner;

class PoundToKg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pounds;

        System.out.print("Enter weight in pounds: ");
        pounds = input.nextDouble();

        double kg = pounds / 2.2;

        System.out.println(pounds + " pounds = " + kg + " kg");
    }
}