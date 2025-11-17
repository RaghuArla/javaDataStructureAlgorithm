package com.datastructures.array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class BestScore {
    public static void main(String[] args) {
        int []myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0};
        findTopTwoScores(myArray);

        withoutJava8(myArray);
    }

    private static int[] withoutJava8(int[] myArray) {
        int firstHighest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int score : myArray) {
            if (score > firstHighest) {
                secondHighest = firstHighest;
                firstHighest = score;
            } else if (score > secondHighest && score < firstHighest) {
                secondHighest = score;
            }
        }

        return new int[]{firstHighest, secondHighest};

    }

    public static int[] findTopTwoScores(int[] array){
        // Convert to Integer[]
        Integer[] boxedArray = Arrays.stream(array)
                .boxed()
                .toArray(Integer[]::new);
        return  Arrays.asList(boxedArray).stream()
                .sorted(Comparator.reverseOrder()).mapToInt(Integer::intValue).toArray();

    }
}
