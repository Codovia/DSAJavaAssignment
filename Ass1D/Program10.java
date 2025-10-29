package com.Ass1D;

public class Program10 {
 public static void main(String[] args) {
     int[] numbers = {10, 15, 22, 7, 9, 18};
     int searchElement = 7;
     boolean found = false;
     for (int num : numbers) {
         if (num == searchElement) {
             found = true;
             break;
         }
     }
     if (found)
         System.out.println(searchElement + " found in the array.");
     else
         System.out.println(searchElement + " not found in the array.");
 }
}

