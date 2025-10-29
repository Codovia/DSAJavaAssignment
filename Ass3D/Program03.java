package com.Ass3D;

import java.util.*;

public class Program03 {
    public static void main(String[] args) {
        String[][][] names = {
            { {"Amit", "Rahul"}, {"Sneha", "Priya"} },
            { {"Karan", "Vikas"}, {"Neha", "Deepak"} }
        };

        ArrayList<String> list = new ArrayList<>();
        for (String[][] arr2D : names) {
            for (String[] arr1D : arr2D) {
                for (String name : arr1D) {
                    list.add(name);
                }
            }
        }

        System.out.println("3D array converted to ArrayList:");
        System.out.println(list);
    }
}

