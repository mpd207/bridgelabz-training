package control_flow.level1;

import java.util.*;
class SumNaturalNumbersFor
{
    public static void main(String args[])
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed minimum natural number and take user input
        int minNaturalNumber=1;
        System.out.print("Enter a natural number: ");
        int number=sc.nextInt();
        //Check whether the entered number is a natural number
        if (number>=minNaturalNumber)
        {
            //Compute sum using formula
            int formulaSum=number*(number+1)/2;
            //Compute sum using for loop
            int forSum=0;
            for (int i=minNaturalNumber;i<=number;i++)
            {
                forSum=forSum+i;
            }
            //Compare the two results and print output
            boolean isMatching=(formulaSum==forSum);
            System.out.println("Sum using formula: " +formulaSum);
            System.out.println("Sum using for loop: " +forSum);
            System.out.println("Both computations match: " +isMatching);
        }
        else
        {
            //Print message if the number is not a natural number
            System.out.println("The number "+number+" is not a natural number");
        }
    }
}