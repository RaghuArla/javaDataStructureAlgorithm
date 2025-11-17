package com.algorithms.bigO;

public class BigOlogN {
    public static void main(String[] args) {

   // for each iteration input is getting double
        int n = 10;
        for (int i = 1; i <= n; i *= 2) {
            System.out.println(i);
        }


    }
}


