package com.Ass1D;

public class Program2 {
 public static void main(String[] args) {
     String[] names = {"Amit", "Rahul", "Sneha", "Priya", "Karan"};
     System.out.println("Names in reverse order:");
     for (int i = names.length - 1; i >= 0; i--) {
         System.out.println(names[i]);
     }
 }
}

