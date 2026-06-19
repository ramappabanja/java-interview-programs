package com.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SmallestMissingPositiveNumber {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.print("Hello and welcome!\n");
//        System.out.println(findSmallestMissingPositiveNumber(Arrays.asList(3, 4, -1, 1,2)));
//        System.out.println(findSmallestMissingPositiveNumber(Arrays.asList(-3, -4, -1, -1,-2)));
        System.out.println(findSmallestMissingPositiveNumber(Arrays.asList(6,1,3,4,5)));
//        System.out.println(findSmallestMissingPositiveNumber(Arrays.asList(1,0)));
    }

    public static int findSmallestMissingPositiveNumber(List<Integer> orderNumbers) {
        List<Integer> collect = orderNumbers.stream().distinct().toList();
        return IntStream.rangeClosed(1, collect.size())
                .filter(value -> !collect.contains(value))
                .findFirst()
                .orElse(0);
    }
}