import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        StringBuilder sb= new StringBuilder();

        for(int i = 0; i < str.length(); i++){
            char cur = str.charAt(i);

            if(Character.isDigit(cur)){
                sb.append(cur);
            }else if((cur >= 'a' && cur <= 'z') || (cur >= 'A' && cur <= 'Z')){
                sb.append(Character.toLowerCase(cur));
            }
        }

        System.out.print(sb.toString());
    }
}