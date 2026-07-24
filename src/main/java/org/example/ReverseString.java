package org.example;

public class ReverseString {
    public String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public String reverseManual(String s) {
        char[] chars = s.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }

}
