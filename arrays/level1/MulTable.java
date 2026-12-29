package arrays.level1;

import java.util.*;
class MulTable
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to print its multiplication table: ");
        int n=sc.nextInt();
        int mul[]=new int[10];
        for(int i=1;i<=10;i++)
        {
            mul[i-1]=n*i;
        }
        for(int i=0;i<10;i++)
        {
            System.out.println(n+" * "+(i+1)+" = "+mul[i]);
        }
        System.out.println("Multiplication table of "+n+" is printed successfully.");
    }
}