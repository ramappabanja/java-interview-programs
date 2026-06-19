package com.practice;

public class MaxOfSubArray {
    public static void main(String[] args) {
        System.out.println("Max of Sub Array {4,-6,3,2} : "+maxOfSubArray(new int[]{4, -6, 3, 2}));

    }

    private static int maxOfSubArray(int[] ints) {
        int maxSofar = ints[0];
        int currentMax = ints[0];

        for(int i =1; i<ints.length; i++){
            currentMax = Math.max(ints[i], currentMax+ints[i]);
            maxSofar = Math.max(maxSofar, currentMax);
        }
        return maxSofar;
    }
}
