package arrays.level2;

import java.util.*;
class StudentGradeCalculator2D
{
    public static void main(String[]args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed constants for array indices, subject count, and grade thresholds
        int physicsIndex=0;
        int chemistryIndex=1;
        int mathsIndex=2;
        int subjectCount=3;
        double subjectDivisor=3.0;
        double minValidMark=0.0;
        double gradeALimit=80.0;
        double gradeBLimit=70.0;
        double gradeCLimit=60.0;
        double gradeDLimit=50.0;
        double gradeELimit=40.0;
        String gradeA="A";
        String gradeB="B";
        String gradeC="C";
        String gradeD="D";
        String gradeE="E";
        String gradeR="R";
        //Take input for the number of students
        System.out.print("Enter the number of students: ");
        int numberOfStudents=sc.nextInt();
        //Create 2D array for marks and 1D arrays for percentages and grades
        double[][]marks=new double[numberOfStudents][subjectCount];
        double[]percentages=new double[numberOfStudents];
        String[]grades=new String[numberOfStudents];
        //Loop to take input for marks in physics, chemistry, and maths
        for(int i=0;i<numberOfStudents;i++)
        {
            System.out.print("Enter Physics marks for student "+(i+1)+": ");
            marks[i][physicsIndex]=sc.nextDouble();
            if(marks[i][physicsIndex]<minValidMark)
            {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
            System.out.print("Enter Chemistry marks for student "+(i+1)+": ");
            marks[i][chemistryIndex]=sc.nextDouble();
            if(marks[i][chemistryIndex]<minValidMark)
            {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
            System.out.print("Enter Maths marks for student "+(i+1)+": ");
            marks[i][mathsIndex]=sc.nextDouble();
            if(marks[i][mathsIndex]<minValidMark)
            {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
        }
        //Loop to calculate percentage from 2D array and assign grade for each student
        for(int i=0;i<numberOfStudents;i++)
        {
            percentages[i]=(marks[i][physicsIndex]+marks[i][chemistryIndex]+marks[i][mathsIndex])/subjectDivisor;
            //Conditional block to determine grade based on percentage guidelines
            if(percentages[i]>=gradeALimit)
            {
                grades[i]=gradeA;
            }
            else if(percentages[i]>=gradeBLimit)
            {
                grades[i]=gradeB;
            }
            else if(percentages[i]>=gradeCLimit)
            {
                grades[i]=gradeC;
            }
            else if(percentages[i]>=gradeDLimit)
            {
                grades[i]=gradeD;
            }
            else if(percentages[i]>=gradeELimit)
            {
                grades[i]=gradeE;
            }
            else
            {
                grades[i]=gradeR;
            }
        }
        //Loop to display marks, percentages, and grades of each student
        for(int i=0;i<numberOfStudents;i++)
        {
            System.out.println("Student "+(i+1)+" -> Physics: "+marks[i][physicsIndex]+", Chemistry: "+marks[i][chemistryIndex]+", Maths: "+marks[i][mathsIndex]+", Percentage: "+percentages[i]+"%, Grade: "+grades[i]);
        }
    }
}