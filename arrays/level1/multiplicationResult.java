package arrays.level1;

import java.util.*;
class multiplicationResult
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to find its multiplication table from 6 to 9: ");
        int number=sc.nextInt();
        int res[]=new int[4];
        for(int i=6;i<=9;i++)
        {
            res[i-6]=number*i;
        }
        System.out.println("Multiplication table of "+number+" from 6 to 9:");
        for(int i=0;i<4;i++)
        {
            System.out.println(number+" * "+(i+6)+" = "+res[i]);
        }
    }
}