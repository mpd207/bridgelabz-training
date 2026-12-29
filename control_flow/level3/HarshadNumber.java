package control_flow.level3;

import java.util.*;
class HarshadNumber
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number=sc.nextInt();
        int sum=0;
        int temp=number;
        while(temp!=0)
        {
            int digit=temp%10;
            sum=sum+digit;
            temp=temp/10;
        }
        if(sum!=0 && number%sum==0)
        {
            System.out.println("Harshad Number");
        }
        else
        {
            System.out.println("Not a Harshad Number");
        }
    }
}