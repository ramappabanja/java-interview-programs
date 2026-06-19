package com.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveAllDuplicates {
    public static void main(String[] args) {
        int[] numbs = {1, 2, 3, 2, 4, 5, 1, 6};
        List<Integer> list = Arrays.stream(numbs).boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(integerLongEntry -> integerLongEntry.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("DUPLICATES REMOVED : "+list);
    }
}
