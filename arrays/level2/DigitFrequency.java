package arrays.level2;

import java.util.*;
class DigitFrequency
{
    public static void main(String[]args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed constants as variables
        int baseTen=10;
        int frequencyArraySize=10;
        long zeroValue=0L;
        int singleDigitCount=1;
        //Take input for a number
        System.out.print("Enter a number: ");
        long number=sc.nextLong();
        //Convert number to positive for digit processing
        long absNumber=Math.abs(number);
        //Find the count of digits in the number
        int digitCount=0;
        if(absNumber==zeroValue)
        {
            digitCount=singleDigitCount;
        }
        else
        {
            long tempCountNumber=absNumber;
            while(tempCountNumber>zeroValue)
            {
                digitCount++;
                tempCountNumber=tempCountNumber/baseTen;
            }
        }
        //Create an array to store the digits of the number
        int[]digits=new int[digitCount];
        //Extract the digits and save them in the digits array
        long tempExtractNumber=absNumber;
        for(int i=0;i<digitCount;i++)
        {
            digits[i]=(int)(tempExtractNumber%baseTen);
            tempExtractNumber=tempExtractNumber/baseTen;
        }
        //Define a frequency array of size 10 and count the frequency of each digit
        int[]frequency=new int[frequencyArraySize];
        for(int i=0;i<digitCount;i++)
        {
            frequency[digits[i]]++;
        }
        //Display the frequency of each digit present in the number
        System.out.println("Frequency of each digit in "+number+":");
        for(int i=0;i<frequencyArraySize;i++)
        {
            if(frequency[i]>0)
            {
                System.out.println("Digit "+i+" occurs "+frequency[i]+" time(s)");
            }
        }
    }
}