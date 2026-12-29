package arrays.level1;

import java.util.*;
class MeanHeightCalculator
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        double height[] = new double[11];
        double sum = 0.0;
        double mean = 0.0;
        System.out.println("Enter the heights of 11 players in meters:");
        for(int i=0;i<height.length;i++)
        {
            height[i]=sc.nextDouble();
            sum+=height[i];
        }
        mean=sum/11;
        System.out.println("The mean height of the football team is: "+mean+" meters");
    }
}
