package com.datastructures.array;

import java.util.Arrays;
import java.util.Scanner;

public class AvgTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many days' temperature ?  ");
        int days=  sc.nextInt();
        int arr[] = new int[days];
        int sum=0;
        for ( int i= 0; i< days ; i++){
            System.out.println("Day "+ (i+1) +"'s high temp: ");
            int next = sc.nextInt();
            sum +=next;
            arr[i]= next;
        }
        double avgTemp = sum/days;
        System.out.println(Arrays.toString(arr));
        System.out.println("Avg Temp : "+avgTemp);

        //count days above avarage
        int above = 0;
        for(int i=0 ; i< days; i++){
            if(arr[i]> avgTemp){
                above++;
            }
        }
        System.out.println("days above average : "+above);

        add(arr);

    }


   static void add(int[] arr){

        if(true | false){
            System.out.println(true);
        }

    }
}
