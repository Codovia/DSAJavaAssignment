package com.Ass2D;

import java.util.*;

public class Program03 {
    public static void main(String[] args) {
        String[][] names = {
            {"Amit", "Rahul", "Sneha"},
            {"Priya", "Karan", "Vikas"}
        };
        ArrayList<String> list = new ArrayList<>();
        for (String[] row : names) {
            for (String name : row) {
                list.add(name);
            }
        }
        System.out.println("2D Array converted to ArrayList:");
        System.out.println(list);
    }
}

