package control_flow.level2;

import java.util.*;
class FizzBuzzWhile
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a positive integer: ");
        int num=sc.nextInt();
        if(num>0)
        {
            int i=1;
            while(i<=num)
            {
                if(i%3==0 && i%5==0)
                {
                    System.out.println("FizzBuzz");
                }
                else if(i%3==0)
                {
                    System.out.println("Fizz");
                }
                else if(i%5==0)
                {
                    System.out.println("Buzz");
                }
                else
                {
                    System.out.println(i);
                }
                i++;
            }
        }
    }
}