package control_flow.level1;

import java.util.*;
class SmallestOfThree
{
    public static void main(String[] args)
    {
        // Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        // Declare and read three numbers from the user
        System.out.print("Enter first number: ");
        int number1=sc.nextInt();
        System.out.print("Enter second number: ");
        int number2=sc.nextInt();
        System.out.print("Enter third number: ");
        int number3=sc.nextInt();
        // Check if the first number is smaller than the other two
        boolean isFirstSmallest=(number1 < number2 && number1 < number3);
        // Display the result
        System.out.println("Is the first number the smallest? "+isFirstSmallest);
    }
}