package arrays.level2;

import java.util.*;
class HeightAge
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int age[]=new int[3];
        int height[]=new int[3];
        String name[]=new String[3];
        for(int i=0;i<3;i++)
        {
            System.out.println("Enter name of friend "+(i+1)+":");
            name[i]=sc.next();
            System.out.println("Enter age of "+name[i]+":");
            age[i]=sc.nextInt();
            System.out.println("Enter height of "+name[i]+" in cm:");
            height[i]=sc.nextInt();
        }
        int youngestIndex=0;
        int tallestIndex=0;
        for(int i=1;i<3;i++)
        {
            if(age[i]<age[youngestIndex])
                youngestIndex=i;
            if(height[i]>height[tallestIndex])
                tallestIndex=i;
        }
        System.out.println("The youngest friend is "+name[youngestIndex]+" with age "+age[youngestIndex]);
        System.out.println("The tallest friend is "+name[tallestIndex]+" with height "+height[tallestIndex]+" cm");
    }
}