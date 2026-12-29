package control_flow.level1;

import java.util.*;
class SumUntilZero
{
    public static void main(String args[])
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed stop value, total accumulator, and user input variable
        double stopValue=0.0;
        double total=0.0;
        System.out.print("Enter a number (0 to stop): ");
        double number=sc.nextDouble();
        //While loop to accumulate numbers until user enters 0
        while (number!=stopValue)
        {
            total=total+number;
            System.out.print("Enter a number (0 to stop): ");
            number=sc.nextDouble();
        }
        //Display the total sum outside the loop
        System.out.println("The total sum is "+total);
    }
}