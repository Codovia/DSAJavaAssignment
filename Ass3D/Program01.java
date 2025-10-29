package com.Ass3D;

public class Program01 {
    public static void main(String[] args) {
        String[][][] names = {
            { {"Amit", "Rahul"}, {"Sneha", "Priya"} },
            { {"Karan", "Vikas"}, {"Neha", "Deepak"} }
        };

        System.out.println("All names in the 3D array:");
        for (int i = 0; i < names.length; i++) {
            for (int j = 0; j < names[i].length; j++) {
                for (int k = 0; k < names[i][j].length; k++) {
                    System.out.println(names[i][j][k]);
                }
            }
        }
    }
}

