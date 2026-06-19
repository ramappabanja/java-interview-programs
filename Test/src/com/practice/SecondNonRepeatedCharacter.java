package com.practice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondNonRepeatedCharacter {
    public static void main(String[] args){
        String str = "Hello World";
        Optional<Character> ch = str.chars().mapToObj(value -> (char)value)
                .filter(character -> !Character.isSpaceChar(character))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream().filter(longEntry -> longEntry.getValue() == 1)
                .map(Map.Entry::getKey)
                .skip(1)
                .findFirst();
        System.out.println("SECOND NON REPEATED CHAR : "+ch.orElse(null));
    }
}
