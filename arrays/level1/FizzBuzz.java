package arrays.level1;

import java.util.*;
class FizzBuzz
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to play FizzBuzz: ");
        int n=sc.nextInt();
        String result[]=new String[n];
        for(int i=0;i<n;i++)
        {
            if(i%3==0 && i%5==0)
                result[i]="FizzBuzz";
            else if(i%3==0)
                result[i]="Fizz";
            else if(i%5==0)
                result[i]="Buzz";
            else
                result[i]=Integer.toString(i);
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Position "+i+" = "+result[i]);
        }
    }
}