package com.practice;

import java.util.*;
import java.util.stream.*;

public class BracketMatching {

    public static void main(String[] args) {

        // Test cases
        List<String> inputs = Arrays.asList(
                "(sdg{[sdgf]}sdfg)",          // valid
                "((dfsdf(gf))gsdf)",          // valid
                "{[sdgf()vsdfsdfs]}",          // valid
                "({[}])",          // invalid — wrong closing order
                "(((",             // invalid — unclosed
                "}])",             // invalid — no opening
                ")",               // valid — empty string
                "([{}])()"         // valid — multiple groups
        );

        inputs.forEach(s ->
                System.out.println("\"" + s + "\" → " + (isValid(s) ? "✅ Valid" : "❌ Invalid"))
        );
    }

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(Character c: s.toCharArray()){
            if(c=='{' || c=='(' || c=='['){
                stack.push(c);
            }

            if(c=='}' || c==')' || c==']'){
                if(stack.isEmpty())
                    return false;

                Character top =  stack.pop();

                if(c=='}' && top!='{') return false;
                if(c==')' && top!='(') return false;
                if(c==']' && top!='[') return false;
            }
        }
        return stack.isEmpty();

//        Map<Character, Character> pairs = Map.of(
//                ')', '(',
//                ']', '[',
//                '}', '{'
//        );
//
//        Set<Character> opening = new HashSet<>(pairs.values()); // ( [ {
//        Set<Character> closing = pairs.keySet();                // ) ] }
//
//        // Use Deque as a stack — process each character as a stream
//        Deque<Character> stack = new ArrayDeque<>();
//
//        return s.chars()
//                .mapToObj(c -> (char) c)
//                .allMatch(c -> {
//                    if (opening.contains(c)) {
//                        stack.push(c);           // push opening bracket
//                        return true;
//                    }
//                    if (closing.contains(c)) {
//                        if (stack.isEmpty()) return false;          // no matching open
//                        return stack.pop() == pairs.get(c);        // must match
//                    }
//                    return true;                // non-bracket char — ignore
//                })
//                && stack.isEmpty();             // all opened must be closed
    }
}
