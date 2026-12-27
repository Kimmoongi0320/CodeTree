import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String str = br.readLine();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < str.length(); i++){
            char cur = str.charAt(i);

            if(Character.isUpperCase(cur)){
                sb.append(Character.toLowerCase(cur));
            }else{
                sb.append(Character.toUpperCase(cur));
            }
        }

        System.out.print(sb.toString());
    }
}