package com.datastructures.array;

import java.util.Arrays;

public class ArrayExcludeFirstAndLastElements {


    public static void main(String[] args) {

        int arr[]= {1,3,45,7};

       int newArr[]=  middle(arr);
        System.out.println(Arrays.toString(newArr));
    }
    public static int[] middle(int[] array) {
        // TODO
        // int[] myArray = {1, 2, 3, 4};

        int newArry[] =null;

        if(array.length  <= 2 ){
            newArry = new int[array.length];
            for(int i=0; i< array.length; i++){
                newArry[i]=array[i];
            }
            return newArry;
        }else if(array.length==3) {
            newArry = new int[array.length -1];
            for(int i=0; i< array.length; i++){
                if( i==0 | (i==array.length-1)){
                }else{
                    newArry[i]=array[i];
                }
            }
            return newArry;
        }else {
            System.out.println("hi");
            newArry = new int[array.length -2];

            for(int i=0; i< array.length; i++){
                if( i==0 | (i==array.length-1)){
                    System.out.println("hi2");
                }else{
                    newArry[i]=array[i];
                }
            }
            return newArry;
        }
    }


}
