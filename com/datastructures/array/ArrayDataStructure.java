package com.datastructures.array;


import java.util.Arrays;
import java.util.stream.Stream;

public class ArrayDataStructure {
	
		public static void main(String[] args) {  
		
		    int arr[]  ;  //declare   //o(1)
			arr = new int[4]; //instantiation  //o(1)

			System.out.println("arr length = " + arr.length);  //o(1)

			arr[0] = 10;  //initialization  //O(1)
			arr[1] = 20;  //initialization  //O(1)
			arr[2] = 30;  //initialization  //O(1)
			arr[3] = 40;  //initialization  //O(1)
			//O(1) + O(1) + O(1) + O(1) + O(1)  = o(N)
			//arr[5] = 50;  //java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4

			System.out.println(Arrays.toString(arr));  //O(N)

			String arrStr[] = {"a","b","c"};   //O(1)
			System.out.println(Arrays.toString(arrStr));  //o(1)








		}
	
	
}