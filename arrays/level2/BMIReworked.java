package arrays.level2;

import java.util.*;
class BMIReworked
{
    public static void main(String[]args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed constants for array indices, limits, and statuses
        int weightIndex=0;
        int heightIndex=1;
        int bmiIndex=2;
        int columnCount=3;
        double minValidValue=0.0;
        double underweightLimit=18.5;
        double normalLimit=25.0;
        double overweightLimit=40.0;
        String statusUnderweight="Underweight";
        String statusNormal="Normal";
        String statusOverweight="Overweight";
        String statusObese="Obese";
        //Take input for number of persons
        System.out.print("Enter number of persons: ");
        int numberOfPersons=sc.nextInt();
        //Create 2D array for weight, height, BMI and 1D array for weight status
        double[][]personData=new double[numberOfPersons][columnCount];
        String[]weightStatus=new String[numberOfPersons];
        //Loop to read valid weight and height and compute BMI
        for(int i=0;i<numberOfPersons;i++)
        {
            System.out.print("Enter weight (kg) for person "+(i+1)+": ");
            double weight=sc.nextDouble();
            while(weight<=minValidValue)
            {
                System.out.print("Please enter a positive weight: ");
                weight=sc.nextDouble();
            }
            System.out.print("Enter height (m) for person "+(i+1)+": ");
            double height=sc.nextDouble();
            while(height<=minValidValue)
            {
                System.out.print("Please enter a positive height: ");
                height=sc.nextDouble();
            }
            personData[i][weightIndex]=weight;
            personData[i][heightIndex]=height;
            personData[i][bmiIndex]=weight/(height*height);
        }
        //Loop to determine weight status using continuous BMI boundaries
        for(int i=0;i<numberOfPersons;i++)
        {
            double bmi=personData[i][bmiIndex];
            if(bmi<underweightLimit)
            {
                weightStatus[i]=statusUnderweight;
            }
            else if(bmi<normalLimit)
            {
                weightStatus[i]=statusNormal;
            }
            else if(bmi<overweightLimit)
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
            System.out.println("Person "+(i+1)+":");
            System.out.println("  Weight: "+personData[i][weightIndex]+" kg");
            System.out.println("  Height: "+personData[i][heightIndex]+" m");
            System.out.println("  BMI: "+personData[i][bmiIndex]);
            System.out.println("  Weight Status: "+weightStatus[i]);
        }
    }
}