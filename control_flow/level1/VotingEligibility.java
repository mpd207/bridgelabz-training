package control_flow.level1;

import java.util.*;
class VotingEligibility
{
    public static void main(String[] args)
    {
        // Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        // Declare fixed voting age and read user age
        int minimumVotingAge=18;
        System.out.print("Enter age: ");
        int age=sc.nextInt();
        // Conditional block to check if age is 18 or older
        if (age>=minimumVotingAge)
        {
            System.out.println("The person's age is "+age+" and can vote.");
        }
        else
        {
            System.out.println("The person's age is "+age+" and cannot vote.");
        }
    }
}