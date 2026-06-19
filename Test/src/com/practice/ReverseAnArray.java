package com.practice;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ReverseAnArray {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        int[] reversedArray = IntStream.range(0, arr.length)
                .map(i -> arr[arr.length - i - 1])
                .toArray();
        System.out.println("reversedArray :::"+ Arrays.toString(reversedArray));
    }
}
