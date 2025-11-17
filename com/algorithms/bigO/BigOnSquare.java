package com.algorithms.bigO;

public class BigOnSquare {
    public static void main(String[] args) {
        nsquare(5);
        ncube(5);
    }


    //time complex : O (n cube)
    public static void  ncube(int x){
        System.out.println("x :"+x);
        int count = 0;
        for(int i=0; i<x; i++) {
            for(int j=0; j<x; j++) {

                for(int k=0; k<x; k++) {
                    System.out.println(k +" : " + j+": "+i);
                    count++;
                }

            }
        }
        System.out.println(count);
    }


    //time complex : O (n square)
    public static void  nsquare(int x){
        System.out.println("x :"+x);
        int count = 0;
        for(int i=0; i<x; i++) {
            for(int j=0; j<x; j++) {
                    System.out.println(j+" : "+i);
                    count++;
            }
        }
        System.out.println(count);
    }
}
