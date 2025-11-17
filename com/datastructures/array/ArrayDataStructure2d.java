package com.datastructures.array;


import java.util.Arrays;

public class ArrayDataStructure2d {
	
		public static void main(String[] args) {  

			//step1: Declare
		    int[][]  int2DArray ;  //declare   //o(1)

			//step:2 instantiation
			int2DArray = new int[2][3]; //o(1)


			System.out.println("arr length = " + int2DArray.length);  //o(1)

			int2DArray[0][0] = 10;  //initialization  //O(1)
			int2DArray[0][1] = 20;  //initialization  //O(1)
			int2DArray[1][0] = 30;  //initialization  //O(1)
			int2DArray[1][1] = 40;  //initialization  //O(1)

			//Time Complex:  O(MN)
			//Space Complx:  O(MN)


			System.out.println(Arrays.deepToString(int2DArray));

			String s2DArray[][] = {{"a","b"},{"c","d"}};   //O(1)
			System.out.println(Arrays.deepToString(s2DArray));  //o(1)





		}
	
	
}