import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String str = br.readLine();

        int answer = 0;

        for(int i = 0; i < str.length(); i++){
            char cur = str.charAt(i);

            if(Character.isDigit(cur)){
                answer += Integer.parseInt(String.valueOf(cur));
            }
        }

        System.out.print(answer);
    }
}