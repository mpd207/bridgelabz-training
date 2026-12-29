package arrays.level1;

import java.util.*;
class MulValues
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        double arr[]=new double[10];
        double total=0.0;
        int index=0;
        while(true) 
        {
            System.out.println("Enter a number (0 or negative to stop): ");
            double num=sc.nextDouble();
            if(num<=0||index>=10)
            {
                break;
            }
            arr[index]=num;
            index++;
        }
        System.out.println("Numbers entered: ");    
        for(int i=0;i<index;i++)
        {
            System.out.println(arr[i]); 
            total+=arr[i];
        }
        System.out.println("Sum of all numbers: "+total);
    }
}