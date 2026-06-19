package com.practice;

public class RemoveAdjucentDuplicates {
    public static void main(String[] args){
//        String str = "abbaca";
        String str = "azxxzy";
        StringBuffer stringBuffer = new StringBuffer();
        for(char c: str.toCharArray()){
            int length =  stringBuffer.length();
            if(length > 0 && stringBuffer.charAt(length-1)==c){
                stringBuffer.deleteCharAt(length-1);
            } else {
                stringBuffer.append(c);
            }
        }
        System.out.println("FINAL STRING AFTER REMOVING ADJACENT DUPLICATE CHARS: "+stringBuffer);
    }
}