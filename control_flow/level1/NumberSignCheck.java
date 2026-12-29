package control_flow.level1;

import java.util.*;
class NumberSignCheck
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed zero value and read user input
        int zeroValue=0;
        System.out.print("Enter a number: ");
        int number=sc.nextInt();
        //Conditional block to determine the sign of the number
        if (number>zeroValue)
        {
            System.out.println("positive");
        }
        else if (number<zeroValue)
        {
            System.out.println("negative");
        }
        else
        {
            System.out.println("zero");
        }
    }
}