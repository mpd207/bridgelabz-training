package programming_element.level2;
import java.util.*;
class SquareSide {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the perimeter of the square: ");
        double perimeter=sc.nextDouble();
        double side=perimeter/4.0;
        System.out.println("The length of the side is "+side+" whose perimeter is "+perimeter);
    }
}