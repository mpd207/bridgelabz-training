package arrays.level2;

import java.util.*;
class Bonus
{
    public static void main(String[] args)
    {
        // Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        // Declare fixed constants as variables
        int employeeCount=10;
        double minValidSalary=0.0;
        double minValidService=0.0;
        double bonusThresholdYears=5.0;
        double highBonusRate=0.05;
        double lowBonusRate=0.02;
        // Declare arrays for employee data and results
        double salary[]=new double[employeeCount];
        double yearsOfService[]=new double[employeeCount];
        double newSalary[]=new double[employeeCount];
        double bonusAmount[]=new double[employeeCount];
        // Declare accumulator variables for totals
        double totalBonus=0.0;
        double totalOldSalary=0.0;
        double totalNewSalary=0.0;
        // Loop to read and validate salary and years of service for each employee
        for(int i=0;i<employeeCount;i++)
        {
            System.out.println("Enter salary for employee "+(i+1)+":");
            salary[i]=sc.nextDouble();
            if(salary[i]<=minValidSalary)
            {
                System.out.println("Invalid salary. Please enter again.");
                i--;
                continue;
            }
            System.out.println("Enter years of service for employee "+(i+1)+":");
            yearsOfService[i]=sc.nextDouble();
            if(yearsOfService[i]<minValidService)
            {
                System.out.println("Invalid years of service. Please enter again.");
                i--;
                continue;
            }
        }
        // Loop to calculate bonus, new salary, and overall totals
        for(int i=0;i<employeeCount;i++)
        {
            if(yearsOfService[i]>bonusThresholdYears)
            {
                bonusAmount[i]=salary[i]*highBonusRate;
            }
            else
            {
                bonusAmount[i]=salary[i]*lowBonusRate;
            }
            newSalary[i]=salary[i]+bonusAmount[i];
            totalBonus+=bonusAmount[i];
            totalOldSalary+=salary[i];
            totalNewSalary+=newSalary[i];
        }
        for(int i=0;i<employeeCount;i++)
{
            System.out.println("Employee "+(i+1)+" - Old Salary: "+salary[i]+", Bonus: "+bonusAmount[i]+", New Salary: "+newSalary[i]);
    }
        // Display total bonus payout and salary summaries
        System.out.println("\nTotal bonus payout: "+totalBonus);
        System.out.println("Total old salary: "+totalOldSalary);
        System.out.println("Total new salary: "+totalNewSalary);
    }
}