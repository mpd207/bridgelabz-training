package com.capgemini.training.programmingelement;
import java.util.*;
class DistanceConverter 
{
    public static void main(String args[]) 
	{
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter distance in feet: ");
        double distanceInFeet=sc.nextDouble();
        double distanceInYards=distanceInFeet/3.0;
        double distanceInMiles=distanceInYards/1760.0;
        System.out.println("The distance in yards is "+distanceInYards+" and the distance in miles is "+distanceInMiles);
    }
}