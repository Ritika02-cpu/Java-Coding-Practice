package com.tka;


public class SeriesProgram {

    public static void main(String[] args) {

        for (int i = 2; i <= 4; i++) {

            System.out.println(i * 100);

            for (int j = 2; j <= i + 1; j++) {

                System.out.print((i * 100 * j) + " ");
            }

            System.out.println();
        }
    }
}
