package com.practice;

/**
 * Write a Java method that:Finds the subarray of size k with the maximum sum. Returns or prints the maximum sum.Prints the elements of the subarray that produce this sum.
 **/

public class MaxSumOfSubArray {

    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        System.out.println(maxSubarraySumAndPrint(arr, k));
    }

    public static int maxSubarraySumAndPrint(int[] arr, int subArraySize) {
        int maxSum;
        int windowSum = 0;
        if (arr.length < subArraySize) {
            return -1;
        }
        for (int i = 0; i < subArraySize; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;
        for (int i = subArraySize; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - subArraySize];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
}