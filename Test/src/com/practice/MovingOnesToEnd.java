package com.practice;

import java.util.Arrays;

public class MovingOnesToEnd {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 5, 1, 6};

        int p = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 1) {
                arr[p] = arr[i];
                p++;
            }
        }
        while (p < arr.length) {
            arr[p] = 1;
            p++;
        }
        System.out.println("ONES MOVED TO END: " + Arrays.toString(arr));
    }
}
