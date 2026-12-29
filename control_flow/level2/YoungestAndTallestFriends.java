package control_flow.level2;

import java.util.*;
class YoungestAndTallestFriends
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age of Amar: ");
        int Amar=sc.nextInt();
        System.out.println("Enter the age of Akbar: ");
        int Akbar=sc.nextInt();
        System.out.println("Enter the age of Anthony: ");
        int Anthony=sc.nextInt();
        System.out.println("Enter the height of Amar: ");
        int AmarHeight=sc.nextInt();
        System.out.println("Enter the height of Akbar: ");
        int AkbarHeight=sc.nextInt();
        System.out.println("Enter the height of Anthony: ");
        int AnthonyHeight=sc.nextInt();
        int youngestAge=Math.min(Amar, Math.min(Akbar,Anthony));
        int tallestHeight=Math.max(AmarHeight, Math.max(AkbarHeight,AnthonyHeight));
        System.out.println("The youngest friend is: "+youngestAge);
        System.out.println("The tallest friend is: "+tallestHeight);    
    }
}