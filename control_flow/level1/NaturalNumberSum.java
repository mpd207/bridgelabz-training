package control_flow.level1;

import java.util.*;
class NaturalNumberSum
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed minimum natural number and read user input
        int minNaturalNumber=1;
        System.out.print("Enter a number: ");
        int number=sc.nextInt();
        // Conditional block to check if the number is a natural number
        if (number>=minNaturalNumber)
        {
            //Calculate sum using formula
            int sum=number*(number+1)/2;
            System.out.println("The sum of "+number+" natural numbers is "+sum);
        }
        else
        {
            //Display message when number is not a natural number
            System.out.println("The number "+number+" is not a natural number");
        }
    }
}