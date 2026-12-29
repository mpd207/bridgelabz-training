package control_flow.level1;

import java.util.*;
class DivisibleByFive
{
    public static void main(String args[])
    {
        // Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        // Declare fixed value and user input variables
        int divisor=5;
        System.out.print("Enter a number: ");
        int number=sc.nextInt();
        // Check divisibility by 5 and store the result
        boolean isDivisible=(number%divisor == 0);
        // Display the result
        System.out.println("Is the number "+number+" divisible by "+divisor+"? "+isDivisible);
    }
}