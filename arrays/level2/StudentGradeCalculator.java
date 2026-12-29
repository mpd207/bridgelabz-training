package arrays.level2;

import java.util.*;
class StudentGradeCalculator
{
    public static void main(String[]args)
    {
        //Create Scanner object to take user input
        Scanner sc=new Scanner(System.in);
        //Declare fixed constants as variables
        double minValidMark=0.0;
        double subjectCount=3.0;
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
        //Create arrays to store marks, percentages, and grades of the students
        double physicsMarks[]=new double[numberOfStudents];
        double chemistryMarks[]=new double[numberOfStudents];
        double mathsMarks[]=new double[numberOfStudents];
        double percentages[]=new double[numberOfStudents];
        String grades[]=new String[numberOfStudents];
        //Loop to take input for marks in physics, chemistry, and maths
        for(int i=0;i<numberOfStudents;i++)
        {
            System.out.print("Enter Physics marks for student "+(i+1)+": ");
            physicsMarks[i]=sc.nextDouble();
            if(physicsMarks[i]<minValidMark)
            {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
            System.out.print("Enter Chemistry marks for student "+(i+1)+": ");
            chemistryMarks[i]=sc.nextDouble();
            if(chemistryMarks[i]<minValidMark)
            {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
            System.out.print("Enter Maths marks for student "+(i+1)+": ");
            mathsMarks[i]=sc.nextDouble();
            if(mathsMarks[i]<minValidMark)
            {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
        }
        //Loop to calculate percentage and assign grade for each student
        for(int i=0;i<numberOfStudents;i++)
        {
            percentages[i]=(physicsMarks[i]+chemistryMarks[i]+mathsMarks[i])/subjectCount;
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
            System.out.println("Student "+(i+1)+" -> Physics: "+physicsMarks[i]+", Chemistry: "+chemistryMarks[i]+", Maths: "+mathsMarks[i]+", Percentage: "+percentages[i]+"%, Grade: "+grades[i]);
        }
    }
}