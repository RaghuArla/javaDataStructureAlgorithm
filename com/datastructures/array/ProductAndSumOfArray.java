package com.datastructures.array;

public class ProductAndSumOfArray {
    public static void main(String[] args) {
        int arr[] = {5,5,5,5};
        spOfArray(arr);

    }

    // T Complex : O(N)
    public static  void spOfArray(int arr[]){
        int sum = 0;
        int product = 1;
        for(int i=0; i< arr.length; i++){
            sum += arr[i];
            product *= arr[i];
        }
        System.out.println(sum+" , "+product);
    }
}
