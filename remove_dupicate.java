package Pratice_code.Strings;
import java.util.*;
public class remove_dupicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name =sc.next();

        int len = name.length();
        char arr[] = name.toCharArray();
        
        for(int i=0;i<len;i++){
            int c=0;
            
            for(int j=0;j<len;j++){
                
                if(arr[i]==arr[j])
                {
                    c++;
                    
                }
            }
            if(c==1){
                System.out.println(arr[i]);
            }
        }
    }
}
