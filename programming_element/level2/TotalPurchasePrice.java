package com.capgemini.training.programmingelement;
import java.util.*;
class TotalPurchasePrice {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter unit price(INR): ");
        double unitPrice=sc.nextDouble();
        System.out.println("Enter quantity: ");
        int quantity=sc.nextInt();
        double totalPrice=unitPrice*quantity;
        System.out.println("The total purchase price is INR "+totalPrice+" if the quantity "+quantity+" and unit price is INR "+unitPrice);
    }
}