package com.practice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SeparateOddAndEvenNumbers {
    public static void main(String[] args) {
        Map<Boolean, List<Integer>> booleanListMap = Stream.of(1, 2, 3, 4, 5, 6, 7, 8)
                .collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("EVEN NUMBERS: "+booleanListMap.get(true));
        System.out.println("ODD NUMBERS: "+booleanListMap.get(false));
    }
}
