package arrays.level1;

/*
Write a program to take user input for 5 numbers and check whether a number is positive,  negative, or zero. Further for positive numbers check if the number is even or odd. Finally compare the first and last elements of the array and display if they equal, greater or less
Hint => 
 */
import java.util.*;
class NumCheck
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 numbers:");
        int arr[]=new int[5];
        for(int i=0;i<5;i++)
        {
            arr[i]=sc.nextInt();
        }
        // Check if each number is positive, negative, or zero
        for(int i=0;i<5;i++)
        {
            if(arr[i]>0)
            {
                System.out.println("The number "+arr[i]+" is positive.");
                if(arr[i]%2==0)
                {
                    System.out.println("The number "+arr[i]+" is even.");
                }
                else
                {
                    System.out.println("The number "+arr[i]+" is odd.");
                }
            }
            else if(arr[i]<0)
            {
                System.out.println("The number "+arr[i]+" is negative.");
            }
            else
            {
                System.out.println("The number "+arr[i]+" is zero.");
            }
        }
        // Compare the first and last elements of the array
        if(arr[0]==arr[4])
        {
            System.out.println("The first and last elements are equal.");
        }
        else if(arr[0]>arr[4])
        {
            System.out.println("The first element is greater than the last element.");
        }
        else
        {
            System.out.println("The first element is less than the last element.");
        }
    }
}