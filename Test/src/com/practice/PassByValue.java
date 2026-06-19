package com.practice;

public class PassByValue {
    public static void main(String[] args){
        int a = 50;
        changeValue(a);
        System.out.println("Value : "+a);
    }

    static void changeValue(int x){
        x=100;
    }
}
