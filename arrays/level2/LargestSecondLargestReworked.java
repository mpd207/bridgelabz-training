package arrays.level2;

import java.util.*;
class ReverseNumber
{
    public static void main(String[] args)
    {
        // Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        // Declare fixed divisor and read user input number
        int baseTen=10;
        System.out.print("Enter a number: ");
        int number=sc.nextInt();
        // Find the count of digits in the number
        int tempNumber=Math.abs(number);
        int digitCount=0;
        if (tempNumber==0)
        {
            digitCount=1;
        }
        else
        {
            while(tempNumber!=0)
            {
                digitCount++;
                tempNumber=tempNumber/baseTen;
            }
        }
        // Extract digits and save them in original order in an array
        int digits[]=new int[digitCount];
        tempNumber=Math.abs(number);
        for (int i=digitCount-1;i>=0;i--)
        {
            digits[i]=tempNumber % baseTen;
            tempNumber=tempNumber/baseTen;
        }
        // Create an array to store the elements of digits array in reverse order
        int reversedDigits[]=new int[digitCount];
        for (int i=0;i<digitCount;i++)
        {
            reversedDigits[i]=digits[digitCount-1-i];
        }
        // Display the elements of the reversed array
        System.out.print("Reversed number: ");
        if (number<0)
        {
            System.out.print("-");
        }
        for (int i=0;i<digitCount;i++)
        {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();
    }
}