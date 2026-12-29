package control_flow.level3;

import java.util.*;
class ArmstrongNumber
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number=sc.nextInt();
        int sum=0;
        int originalNumber=number;
        while(originalNumber!=0)
        {
            int digit=originalNumber%10;
            sum=sum+(digit*digit*digit);
            originalNumber=originalNumber/10;
        }
        if(number==sum)
        {
            System.out.println(number+" is an Armstrong Number.");
        }
        else
        {
            System.out.println(number+" is not an Armstrong Number.");
        }
    }
}