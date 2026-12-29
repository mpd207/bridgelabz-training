package control_flow.level3;

import java.util.*;
class BMICalculator
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter weight in kg: ");
        double weight=sc.nextDouble();
        System.out.println("Enter height in cm: ");
        double height=sc.nextDouble();
        double heightInMeters=height/100.0;
        double bmi=weight/(heightInMeters*heightInMeters);
        String status;
        if(bmi<18.5)
        {
            status="Underweight";
        }
        else if(bmi<25.0)
        {
            status="Normal";
        }
        else if(bmi<40.0)
        {
            status="Overweight";
        }
        else
        {
            status="Obese";
        }
        System.out.println("BMI: "+bmi);
        System.out.println("Status: "+status);
    }
}