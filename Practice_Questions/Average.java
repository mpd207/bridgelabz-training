package practicequestions;

import java.util.*;
class Average
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number:");
        int n1=sc.nextInt();
        System.out.println("Enter the second number:");
        int n2=sc.nextInt();
        System.out.println("Enter the third number:");
        int n3=sc.nextInt();
        int sum=n1+n2+n3;
        double average=(double) sum/3;
        System.out.println("The average is: " +average);
    }
}