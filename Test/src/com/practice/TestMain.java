package com.practice;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
//Tawant/5th3rd Backend Developer
public class TestMain {
    public static void main(String[] args){
        System.out.println("HELLO");
//        1. Record
//        2. Multiline String
//        3. Vurtual Threads
//        4. Try with resources
//        5. Arrays.list
//        6. MultiCatch Exceptions
//        7. Improved switch case
//        8.
        boolean b = Arrays.asList(1, 5, 4)
                .stream()
                .anyMatch(integer -> integer % 2 == 0);
        System.out.println("the Result is : "+b);
    }

Function function = (a) -> (Integer)a;

    Supplier supplier = () -> "test";
    Consumer consumer = (a) -> System.out.println(a);

//    what type of GC using
//    what are jvm memory segments,
//    Terraform
//    Backbase
//  How many AKS nodes are you using
// Java8 short cercuit methods
//    JVM classloader types


}

