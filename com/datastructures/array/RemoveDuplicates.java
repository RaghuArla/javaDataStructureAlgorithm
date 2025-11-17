package com.datastructures.array;

import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int arr[]= {1, 1, 2, 2, 3, 4, 5};
        System.out.println( Arrays.toString(removeDuplicatesV1(arr)));
    }
    public static int[] removeDuplicates(int[] arr) {
        //   TODO

        int duparr[] = null;
        int count=0;
        for(int i=0; i< arr.length; i++){
                for(int j=i+1; j< arr.length; j++){
                    if(arr[i]==arr[j]){
                        System.out.print("\t "+arr[i]);
                       // duparr[i]= arr[i];
                        arr[i]= Integer.MIN_VALUE;
                        count++;
                    }
                }
        }
        System.out.println("count : "+count);
        duparr = new int[arr.length -count];


        int x=0;
        for(int k =0 ; k< arr.length; k++){

            if(arr[k]== Integer.MIN_VALUE){
                // break;
            }else {
                duparr[x] = arr[k];
                x++;
            }

        }
        System.out.println(Arrays.toString(arr));
        return duparr;

    }


    public static int[] removeDuplicatesV1(int[] array) {
        int n = array.length;
        int[] uniqueArray = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;
            for (int j = i + 1; j < n; j++) {
                if (array[i] == array[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                uniqueArray[index++] = array[i];
            }
        }

        return Arrays.copyOf(uniqueArray, index);
    }
}
