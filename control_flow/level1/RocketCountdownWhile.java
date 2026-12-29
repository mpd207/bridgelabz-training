package control_flow.level1;

import java.util.*;
class RocketCountdownWhile
{
    public static void main(String[] args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed end value and take countdown starting value from user
        int finalCount=1;
        System.out.println("Enter countdown starting value: ");
        int counter=sc.nextInt();
        //While loop to count down from user input to 1
        while(counter>=finalCount)
        {
            System.out.println(counter);
            counter--;
        }
	}
}