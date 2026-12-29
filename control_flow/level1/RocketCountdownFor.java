package control_flow.level1;

import java.util.*;
class RocketCountdownFor
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed end value and take countdown starting value from user
        System.out.print("Enter countdown starting value: ");
        int startCount=sc.nextInt();
        //For loop to count down from user input to 1
        for (int i=startCount;i>=1;i--)
        {
            System.out.println(i);
        }
    }
}