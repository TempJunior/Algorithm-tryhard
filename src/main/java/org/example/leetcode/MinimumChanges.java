package org.example.leetcode;

public class MinimumChanges {
    public int minOperations(String s) {
        int conta1 = 0;
        int conta2 = 0;

        for (int i = 0; i < s.length(); i++){
            var c = s.charAt(i);
            if (i % 2 == 0 && c == '1' || i % 2 != 0 && c == '0'){
                conta1++;
            } else {
                conta2++;
            }
        }

        return Math.min(conta1, conta2);
    }

    public static void main(String[] args) {
        MinimumChanges minimumChanges = new MinimumChanges();
        System.out.println(minimumChanges.minOperations("1111"));
    }
}
