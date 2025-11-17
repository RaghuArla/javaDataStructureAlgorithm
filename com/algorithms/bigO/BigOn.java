package com.algorithms.bigO;

public class BigOn {
    public static void main(String[] args) {
        multiply(100);
    }


    // O2n
    // drop constant
    // on
    public static void  multiply(int x){
        for(int i=0; i<x; i++) {
            System.out.println(" result :" + i);
        }
        for(int j=0; j<x; j++) {
            System.out.println(" result :" + j);
        }
    }
}
