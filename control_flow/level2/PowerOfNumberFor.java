package control_flow.level2;

import java.util.*;
class PowerOfNumberFor
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the base number: ");
        int number=sc.nextInt();
        System.out.println("Enter the power: ");
        int power=sc.nextInt();
        if(number<=0 || power<=0)
        {
            System.out.println("Please enter positive integers.");
        }
        else
        {
            int result=1;
            for(int i=1;i<=power;i++)
            {
                result=result*number;
            }
            System.out.println(number+" raised to the power "+power+" is: "+result);
        }
    }
}