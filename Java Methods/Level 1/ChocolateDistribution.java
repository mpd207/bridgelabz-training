package methods.level1;

import java.util.*;
class ChocolateDistribution
{
	public static int[] findRemainderAndQuotient(int number,int divisor)
	{
		return new int[]{number%divisor,number/divisor};
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int numberOfChocolates=sc.nextInt();
		int numberOfChildren=sc.nextInt();
		int[] res=findRemainderAndQuotient(numberOfChocolates,numberOfChildren);
		System.out.println("Chocolates per child: "+res[1]);
		System.out.println("Remaining chocolates: "+res[0]);
	}
}