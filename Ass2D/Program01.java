package com.Ass2D;

public class Program01 {
    public static void main(String[] args) {
        String[][] names = {
            {"Amit", "Rahul", "Sneha"},
            {"Priya", "Karan", "Vikas"}
        };
        System.out.println("All names in the 2D array:");
        for (int i = 0; i < names.length; i++) {
            for (int j = 0; j < names[i].length; j++) {
                System.out.println(names[i][j]);
            }
        }
    }
}

