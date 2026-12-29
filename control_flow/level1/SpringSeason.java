package control_flow.level1;

import java.util.*;
class SpringSeason
{
    public static void main(String[] args)
    {
        //Read month and day from command-line arguments
        int month=Integer.parseInt(args[0]);
        int day=Integer.parseInt(args[1]);
        //Declare fixed month and day limits for Spring Season (March 20 to June 20)
        int march=3;
        int april=4;
        int may=5;
        int june=6;
        int springStartDay=20;
        int springEndDay=20;
        int minDay=1;
        int daysInMarch=31;
        int daysInApril=30;
        int daysInMay=31;
        //Evaluate whether the date falls in Spring Season
        boolean isSpringSeason=(month == march && day >= springStartDay && day <= daysInMarch) ||
                               (month == april && day >= minDay && day <= daysInApril) ||
                               (month == may && day >= minDay && day <= daysInMay) ||
                               (month == june && day >= minDay && day <= springEndDay);

        //Conditional block to print the season status
        if (isSpringSeason)
        {
            System.out.println("Its a Spring Season");
        }
        else
        {
            System.out.println("Not a Spring Season");
        }
    }
}