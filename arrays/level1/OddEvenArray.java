package arrays.level1;

import java.util.*;
class OddEvenArray
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a natural number");
        int n=sc.nextInt();
        if(n<=0)
        {
            System.out.println("Error: Please enter a natural number greater than 0");
            return;
        }
        int evenArray[]=new int[n/2+1];
        int oddArray[]=new int[n/2+1];
        int evenIndex=0,oddIndex=0;
        for(int i=1;i<=n;i++)
        {
            if(i%2==0)
            {
                evenArray[evenIndex]=i;
                evenIndex++;
            }
            else
            {
                oddArray[oddIndex]=i;
                oddIndex++;
            }
        }
        System.out.print("Even numbers: ");
        for(int i=0;i<evenIndex;i++)
        {
            System.out.print(evenArray[i]+" ");
        }
        System.out.println();
        System.out.print("Odd numbers: ");
        for(int i=0;i<oddIndex;i++)
        {
            System.out.print(oddArray[i]+" ");
        }
        System.out.println();
    }
}