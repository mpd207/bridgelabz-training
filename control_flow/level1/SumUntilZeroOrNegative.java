package control_flow.level1;

import java.util.*;
class SumUntilZeroOrNegative
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed boundary value, total accumulator, and input variable
        double stopBoundary=0.0;
        double total=0.0;
        double number=0.0;
        //Infinite while loop that terminates when user enters 0 or a negative number
        while(true)
        {
            System.out.print("Enter a number (0 or negative to stop): ");
            number=sc.nextDouble();
            //Conditional block to break the loop on 0 or negative input
            if(number<=stopBoundary)
            {
                break;
            }
            // Add positive number to total
            total=total+number;
        }
        //Display the total sum
        System.out.println("The total sum is " + total);
    }
}