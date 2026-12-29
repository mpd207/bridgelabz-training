package control_flow.level3;

import java.util.*;
class SwitchCalculator
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number: ");
        double first=sc.nextDouble();
        System.out.println("Enter second number: ");
        double second=sc.nextDouble();
        System.out.println("Enter operator (+, -, *, /): ");
        String op=sc.next();
        switch(op)
        {
            case "+":
                System.out.println("Result: "+(first+second));
                break;
            case "-":
                System.out.println("Result: "+(first-second));
                break;
            case "*":
                System.out.println("Result: "+(first*second));
                break;
            case "/":
                if(second==0)
                {
                    System.out.println("Cannot divide by zero.");
                }
                else
                {
                    System.out.println("Result: "+(first/second));
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
    }
}