package control_flow.level2;

import java.util.*;
class OddEven
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        if(n<=0)
        {
            System.out.println("Please enter a natural number greater than 0.");
        }
        else
        {
            for(int i=1;i<=n;i++)
            {
                if(i%2==0)
                {
                    System.out.println(i+ " is an even number.");
                }
                else
                {
                    System.out.println(i+ " is an odd number.");
                }
            }
        }
    }
}