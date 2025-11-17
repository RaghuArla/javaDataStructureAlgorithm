package com.datastructures.array;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        SingleDimentionalArray sdarr = new SingleDimentionalArray(5);
        sdarr.insert(0,0);
        sdarr.insert(1,20);
        sdarr.insert(0,10);
        sdarr.insert(2,40);
        sdarr.insert(5,50);
        sdarr.insert(3,80);

        System.out.println(Arrays.toString(sdarr.arrSd));
        int thirdArr= sdarr.arrSd[3];  // O(1)
        System.out.println(thirdArr);
        try {
            System.out.println(sdarr.arrSd[5]);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        //traverse array
        sdarr.traverseArray();

        //search elelemnt in array
        sdarr.searchInArray(10);
        sdarr.searchInArray(20);
        sdarr.searchInArray(200);

        //delete element
        sdarr.deleteValue(0);
        System.out.println(sdarr.arrSd[0]);



        //2d array
        TwoDimentionalArray sda = new TwoDimentionalArray(3,3);
        sda.insertValueInArray(0,0,10);
        sda.insertValueInArray(0,0,20);
        sda.insertValueInArray(0,2,200);
        sda.insertValueInArray(0,1,100);
        sda.insertValueInArray(1,0,100);
        sda.insertValueInArray(1,1,200);
        System.out.println(Arrays.deepToString(sda.arr));

        System.out.println("2D array size (row size) "+ sda.arr.length);

        //accessing 2d elements
        sda.accessCell(0,2);

        //traverse
        sda.traverseArray();

        //search value in array
        sda.searchIn2DArray(200);

        //delete value
        sda.deleteValue(0,2);
        System.out.println(Arrays.deepToString(sda.arr));


    }
}
