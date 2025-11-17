package com.algorithms.bigO;

public class BigODropNonDominantTerms {

    public static void main(String[] args) {
        multiply(5);
    }


    // no of operation = n*n + n
    // n*n   9 as 2nd individual loop is non dominant so we womit;
    // as num increate the first loop with vary but in 2nd loop it will be fix n times so we drop 2nd look (n)


    public static void  multiply(int x){
        System.out.println("x :"+x);
        int count = 0;
        for(int i=0; i<x; i++) {
            for(int j=0; j<x; j++) {
                System.out.println(j+": "+i);
            }
        }

        for(int k=0; k<x; k++) {
            System.out.println(k );
        }


    }
}
