package com.practice;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class UniquesSortedValues {
    public static void main(String[] args) {
        Map<String, Integer> inputMap = new LinkedHashMap<>();
        inputMap.put("Alice",  400);
        inputMap.put("Bob",    200);
        inputMap.put("Carol",  400);  // duplicate of Alice
        inputMap.put("Dave",   100);
        inputMap.put("Eve",    300);
        inputMap.put("Frank",  200);  // duplicate of Bob

        System.out.println("Input  : " + inputMap);

        Set<Integer> seen = new LinkedHashSet<>();
        Map<String, Integer> resultMap = inputMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .filter(stringIntegerEntry -> seen.add(stringIntegerEntry.getValue()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> b,
                        LinkedHashMap::new
                ));
        System.out.println("resultMap  : " + resultMap);

        Set<Integer> seen2 = new LinkedHashSet<>();
        Map<Integer, String> resultMap2 = inputMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .filter(stringIntegerEntry -> seen2.add(stringIntegerEntry.getValue()))
                .collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey,
                (a,b)-> b,
                LinkedHashMap::new));

        System.out.println("resultMap2  : " + resultMap2);
    }
}
