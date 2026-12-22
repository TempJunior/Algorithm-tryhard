package org.example.leetcode;

public class Palidromo {
    public boolean isPalindrome(int x) {
        if (x < 0) {return false;}
        String invertido = "";
        String tempNumber = String.valueOf(x);
        for(int i = tempNumber.length() - 1; i >= 0; i--){
            int digito = Character.getNumericValue(tempNumber.charAt(i));
            invertido += Integer.toString(digito);
        }
        var invertidoNumber = Integer.parseInt(invertido);
        System.out.println(invertido);
        System.out.println(invertidoNumber);
        if(invertidoNumber == x) {return true;} else {return false;}
    }

    public static void main(String[] args) {
        Palidromo palidromo = new Palidromo();
        System.out.println(palidromo.isPalindrome(-121));
    }
}
