package control_flow.level2;

import java.util.*;
class EmployeeBonus
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter salary: ");
        double salary=sc.nextDouble();
        System.out.println("Enter years of service: ");
        int yearsOfService=sc.nextInt();
        double bonus=0;
        if(yearsOfService>5) 
        {
            bonus=salary*0.05;
        }
        System.out.println("Bonus amount: "+bonus);
    }
}