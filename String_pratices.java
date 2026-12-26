package Pratice_code.Strings;
import java.util.*;
class String_pratices{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        String name =sc.next();
        String og = name;

        String rev = "";
        for(int i=name.length()-1;i>=0;i--){
            rev +=name.charAt(i);
        }
        System.out.print(rev);

        if(og.equals(rev)){
            System.out.print("YES");
        }
        else{
            System.out.print("NOPE");
        }

        

    }
}