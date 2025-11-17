package com.datastructures.array;

public class MissingNumberInArray {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,6};
        System.out.println(findMissingNumberInArray(arr));
    }
    static int findMissingNumberInArray(int[] arr) {
        // TODO
        int len= arr.length+1;
        int sum =  (len * ( len +1) )/2;
        int actSum=0;
        System.out.println(len +" "+sum);
        for ( int i =0 ; i< arr.length ; i++){
            actSum += arr[i];
        }
        System.out.println(actSum);
        return sum-actSum;
    }
}
