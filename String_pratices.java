package Pratice_code.Strings;
import java.util.*;
class String_pratices{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        String name =sc.next();

        HashMap<Character,Integer> map = new HashMap<>();
        char []c = name.toCharArray();
        for(char ch:c){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> entry:map.entrySet()){
            System.out.println(entry.getKey()+":"+entry.getValue());
        }

    }
}