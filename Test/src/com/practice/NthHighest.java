package com.practice;

import java.util.Collections;
import java.util.Optional;
import java.util.stream.Stream;

public class NthHighest {
    public static void main(String[] args){
        Integer[] numbers = {10, 50, 40, 50, 20, 30, 10};
        int n = 3;
        System.out.println("Nth Highest from Array : "+nthHighest(numbers, n));
    }

    private static Integer nthHighest(Integer[] numbers, int n) {
        Optional<Integer> first = Stream.of(numbers)
                .distinct()
                .sorted(Collections.reverseOrder())
                .skip(n - 1)
                .findFirst();
        return first.orElse(-1);
    }
}
