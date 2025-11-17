package com.datastructures.array;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int arrA[]= {1,2,3,4,5};
       // reverse(arrA);
        reverseSwap(arrA);
    }

     static void reverse(int arr[]){
        for(int i= arr.length-1; i>=0; i--){
            System.out.println(arr[i]);
        }
    }


    //Timecomplex:  O(n)

    /**
     *
     *    [  1,2,3,4,5]
     *    step1: [5, 2, 3, 4, 1]
     *    step2: [5, 4, 3, 2, 1]
     */

    //Timecomplex: o(n) 
    static void reverseSwap(int arr[]){
        System.out.println("aar.lenght/2 : "+ arr.length/2);
        for(int i= 0; i< arr.length/2; i++){  // o(n/2)
           int other= arr.length-i-1;       //o(1)
           int temp= arr[i];   //o(1)
            System.out.println("i : "+i);
           System.out.println("other "+other+" temp: "+temp);
           arr[i]=arr[other];  //o(1)
           arr[other]= temp;  //o(1)

            System.out.println("arr[i] "+other+" arr[other]: "+temp);

            System.out.println(Arrays.toString(arr));
        }
        System.out.println(Arrays.toString(arr));
    }
}
