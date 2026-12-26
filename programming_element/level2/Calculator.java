package com.capgemini.training.programmingelement;
import java.util.*;
class Calculator
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number: ");
		float number1=sc.nextFloat();
		System.out.println("Enter second number: ");
		float number2=sc.nextFloat();
		System.out.println("Addition result: "+add(number1,number2));
		System.out.println("Subtraction result: "+sub(number1,number2));
		System.out.println("Multiplication result: "+mul(number1,number2));
		System.out.println("Division result: "+div(number1,number2));
		
	}
	public static float add(float num1,float num2)
	{
		return(num1+num2);
	}
	public static float sub(float num1,float num2)
	{
		return(num1-num2);
	}
	public static float mul(float num1,float num2)
	{
		return(num1*num2);
	}
	public static float div(float num1,float num2)
	{
		return(num1/num2);
	}
}