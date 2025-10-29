package com.Ass1D;

public class Program9 {
 public static void main(String[] args) {
     int[] numbers = {10, 15, 22, 7, 9, 18};
     int skipElement = 22;
     System.out.println("Array after skipping element " + skipElement + ":");
     for (int num : numbers) {
         if (num == skipElement)
             continue;
         System.out.println(num);
     }
 }
}

