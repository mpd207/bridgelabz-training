package control_flow.level1;

import java.util.*;
class FactorialWhile
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed minimum positive integer and take user input
        int minPositiveInteger=1;
        System.out.print("Enter a positive integer: ");
        int number=sc.nextInt();
        //Check if the user entered a positive integer
        if (number>=minPositiveInteger)
        {
            //Initialize factorial result and counter
            long factorial=1;
            int counter=minPositiveInteger;
            //Compute factorial using while loop
            while(counter<=number)
            {
                factorial=factorial*counter;
                counter++;
            }
            //Print the factorial result
            System.out.println("The factorial of "+number+" is "+factorial);
        }
        else
        {
            //Print message if input is not a positive integer
            System.out.println("The number "+number+" is not a positive integer");
        }
    }
}