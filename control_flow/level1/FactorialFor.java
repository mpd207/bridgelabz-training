package control_flow.level1;

import java.util.*;
class FactorialFor
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed minimum natural number and take user input
        int minNaturalNumber=1;
        System.out.print("Enter a natural number: ");
        int number=sc.nextInt();
        //Check if the user entered a natural number
        if (number>=minNaturalNumber)
        {
            //Initialize factorial result
            long factorial=1;
            // Compute factorial using for loop
            for (int counter=minNaturalNumber; counter <= number; counter++)
            {
                factorial=factorial*counter;
            }
            //Print the factorial result
            System.out.println("The factorial of "+number+" is "+factorial);
        }
        else
        {
            //Print message if input is not a natural number
            System.out.println("The number "+number+ " is not a natural number");
        }
	}
}