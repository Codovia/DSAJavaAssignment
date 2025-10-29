package com.Ass1D;

public class Program6 {
 public static void main(String[] args) {
     int[] numbers = {10, 15, 22, 7, 9, 18};
     int evenCount = 0, oddCount = 0;
     for (int num : numbers) {
         if (num % 2 == 0)
             evenCount++;
         else
             oddCount++;
     }
     System.out.println("Even numbers count: " + evenCount);
     System.out.println("Odd numbers count: " + oddCount);
 }
}

