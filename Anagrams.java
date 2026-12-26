package Pratice_code.Strings;

import java.util.Arrays;

public class Anagrams {
    public static void main(String[] args) {
        String name1 = "lihsten";
        char [] arr1 = name1.toCharArray();
        String name2 = "silkent";
        char []arr2 = name2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(arr1.length!=arr2.length){
            System.out.print("NOT AN ANAGRAMS");
            return;
        }
        for(int i=0;i<arr1.length;i++){
           if(arr1[i]!=arr2[i]){
            System.out.println("NOT AN ANAGRAMS");
            return;
           }
        }
        System.out.println("YES ANAGRAMS");


    }
}
