package com.practice;

import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;
/*
 Anagrams Strings-
ex :  ["listen", "silent", "enlist"],
  ["hello", "olleh"],
x :  ["listen", "silent", "enlist"],
  ["hello", "olleh"],
  */

public class AnagramTest {

    public static void main(String[] args) {

        String s1="hello";
        String s2="olleh";
        System.out.println("IS ANAGRAM : "+isAnagrams(s1, s2));
    }

    private static boolean isAnagrams(String s1, String s2){
        if(s1==null | s2==null | s1.length()!=s2.length())
            return false;
        String sortedString1 = s1.toLowerCase().chars().sorted().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());
        String sortedString2 = s2.toLowerCase().chars().sorted().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());
        return sortedString1.equals(sortedString2);
    }
}