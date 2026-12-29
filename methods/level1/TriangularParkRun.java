package methods.level1;

import java.util.*;
class TriangularParkRun
{
	static double calculateRounds(double s1,double s2,double s3)
	{
		double perimeter=s1+s2+s3;
		return 5000.0/perimeter;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		double s1=sc.nextDouble();
		double s2=sc.nextDouble();
		double s3=sc.nextDouble();
		System.out.println("Rounds required: "+calculateRounds(s1,s2,s3));
	}
}