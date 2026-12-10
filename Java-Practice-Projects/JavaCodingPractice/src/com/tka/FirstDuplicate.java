package com.tka;


import java.util.HashSet;

public class FirstDuplicate {

    public static void main(String[] args) {

        int arr[] = {11, 22, 33, 44, 55, 33, 22, 11, 22};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (set.contains(arr[i])) {

                System.out.println("First Duplicate: " + arr[i]);
                break;
            }

            set.add(arr[i]);
        }
    }
}
