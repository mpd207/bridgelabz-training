package arrays.level2;

import java.util.*;
class TeamBMICalculator
{
    public static void main(String args[])
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed constants as variables
        double cmToMetersDivisor=100.0;
        double underweightLimit=18.5;
        double normalLimit=25.0;
        double overweightLimit=40.0;
        String statusUnderweight="Underweight";
        String statusNormal="Normal";
        String statusOverweight="Overweight";
        String statusObese="Obese";
        //Take input for the number of persons
        System.out.print("Enter the number of persons: ");
        int numberOfPersons=sc.nextInt();
        //Create arrays to store weight, height, BMI, and weight status
        double weight[]=new double[numberOfPersons];
        double height[]=new double[numberOfPersons];
        double bmi[]=new double[numberOfPersons];
        String weightStatus[]=new String[numberOfPersons];
        //Loop to take input for weight and height of each person
        for(int i=0;i<numberOfPersons;i++)
        {
            System.out.print("Enter weight (in kg) for person "+(i+1)+": ");
            weight[i]=sc.nextDouble();
            System.out.print("Enter height (in cm) for person "+(i+1)+": ");
            height[i]=sc.nextDouble();
        }
        //Loop to calculate BMI and determine weight status for each person
        for(int i=0;i<numberOfPersons;i++)
        {
            double heightInMeters=height[i]/cmToMetersDivisor;
            bmi[i]=weight[i]/(heightInMeters*heightInMeters);
            //Conditional block to assign weight status based on BMI table
            if(bmi[i]<underweightLimit)
            {
                weightStatus[i]=statusUnderweight;
            }
            else if(bmi[i]<normalLimit)
            {
                weightStatus[i]=statusNormal;
            }
            else if(bmi[i]<overweightLimit)
            {
                weightStatus[i]=statusOverweight;
            }
            else
            {
                weightStatus[i]=statusObese;
            }
        }
        //Loop to display height, weight, BMI, and weight status of each person
        for(int i=0;i<numberOfPersons;i++)
        {
            System.out.println("Person "+(i+1)+" -> Height: "+height[i]+" cm, Weight: "+weight[i]+" kg, BMI: "+bmi[i]+", Status: "+weightStatus[i]);
        }
    }
} 