package arrays.level2;

import java.util.*;

class LargestSecondLargestReworked
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed values for array sizing and digit extraction
        int initialMaxDigit=10;
        int sizeIncrement=10;
        int baseTen=10;
        long zeroValue=0L;
        //Take a number as input from the user
        System.out.print("Enter a number: ");
        long number=sc.nextLong();
        //Convert negative numbers to positive so digits can be extracted cleanly
        if (number<zeroValue)
        {
            number=Math.abs(number);
        }
        //Initialize maxDigit, digits array, and index counter
        int maxDigit=initialMaxDigit;
        int digits[]=new int[maxDigit];
        int index=0;
        // Handle the case where the entered number is 0
        if (number==zeroValue)
        {
            digits[index]=(int) zeroValue;
            index++;
        }
        //Extract digits from the number and resize array dynamically when full
        while (number!=zeroValue)
        {
            //Resize digits array by 10 if index reaches maxDigit
            if (index==maxDigit)
            {
                maxDigit+=sizeIncrement;
                int temp[]=new int[maxDigit];
                //Copy existing digits into the larger temp array
                for(int j=0;j<digits.length;j++)
                {
                    temp[j]=digits[j];
                }
                //Assign temp array reference back to digits
                digits=temp;
            }
            //Store the last digit and remove it from number
            digits[index]=(int) (number%baseTen);
            index++;
            number=number/baseTen;
        }
        //Initialize variables to track largest and second largest digits
        int largest=-1;
        int secondLargest=-1;
        //  Traverse only the stored digits (up to index) to find largest and second largest
        for(int i=0;i<index;i++)
        {
            if(digits[i]>largest)
            {
                secondLargest=largest;
                largest=digits[i];
            }
            else if(digits[i]>secondLargest && digits[i]!=largest)
            {
                secondLargest=digits[i];
            }
        }
        // Display the results
        System.out.println("Largest digit: " +largest);
        System.out.println("Second largest digit: " +secondLargest);
    }
}