package arrays.level1;

import java.util.*;
class Copy2DArray
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int row=sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int column=sc.nextInt();
        int matrix[][]=new int[row][column];
        System.out.println("Enter the elements of the matrix: ");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }
        int array[]=new int[row*column];
        int index=0;
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                array[index]=matrix[i][j];
                index++;
            }
        }
        System.out.println("The elements of the 1D array are: ");
        for(int i=0;i<array.length;i++)
        {
            System.out.print(array[i]+" ");
        }
    }
}