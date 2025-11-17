package com.datastructures.array;

public class PairFromArray {
    public static void main(String[] args) {

        int arrA[]= {1,2,3,4,5};
        int arrB[]= {1,7,6,8,4};
        //printPair(arrA);
        //printUnorderedPair(arrA);
        printUnorderedPairTwo(arrA,arrB);
    }

    //Time Complexity: O(n square)
    public static void printPair(int arr[]){
        for(int i=0; i< arr.length; i++){
            for(int j=0; j< arr.length; j++){
                System.out.println(arr[i]+" : "+arr[j]);
            }
        }
    }

    //Time Complexity: O(n square)

    /**
     *
     * @param arr
     * counting the iterations (2nd loop)
     * 1 -  n-1
     * 2-   n-2
     * 3-   n-3
     * .
     * (n-1)+ (n-2) + (n-3) ..+2 +1
     * (n-1)+ (n-2) + (n-3) ..+2 +1
     * n(n-1)/2
     * n2/2 -  n/2
     * after ignoring constant 2 from n2/2 and non dominant term from n/2
     * bigOn2  (square)
     *
     * using avarage work
     * outer loop:  n times
     * inner loop ?
     *   1-   10
     *   2-   9
     *   3-   8
     *   = 5   ( n/2 = 10/2)
     *   n/2
     *   n
     *   n * N = n2 (square)
     */
    public static void printUnorderedPair(int arr[]){
        for(int i=0; i< arr.length; i++){
            for(int j=i+1; j< arr.length; j++){
                System.out.println(arr[i]+" : "+arr[j]);
            }
        }
    }



    //Time Complex : O(MN)
    public static void printUnorderedPairTwo(int arrA[], int arrB[]){
        for(int i=0; i< arrA.length; i++){
            for(int j=0; j< arrB.length; j++){
                if(arrA[i] < arrB[j]) {
                    System.out.println(arrA[i] + " : " + arrB[j]);
                }
            }
        }
    }


    //Time Complex : O(MN)
    public static void printUnorderedPairThree(int arrA[], int arrB[]){
        for(int i=0; i< arrA.length; i++){   //o(m)
            for(int j=0; j< arrB.length; j++){  //o(n)
                for(int k=0; k< 1000000; k++){  // o(1)
                    System.out.println(arrA[i] + " : " + arrB[j]);  //o(1)
                }
            }
        }
    }

}
