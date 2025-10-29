package com.Ass3D;

public class Program02 {
    public static void main(String[] args) {
        String[][][] names = {
            { {"Amit", "Rahul"}, {"Sneha", "Priya"} },
            { {"Karan", "Vikas"}, {"Neha", "Deepak"} }
        };

        System.out.println("Names in reverse order:");
        for (int i = names.length - 1; i >= 0; i--) {
            for (int j = names[i].length - 1; j >= 0; j--) {
                for (int k = names[i][j].length - 1; k >= 0; k--) {
                    System.out.println(names[i][j][k]);
                }
            }
        }
    }
}

