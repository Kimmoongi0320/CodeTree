import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String a = br.readLine();
        StringBuilder sb = new StringBuilder();

        int answer = 0;
        for(int i = 0; i < a.length(); i++){
            Character cur = a.charAt(i);
            if(Character.isDigit(cur)){
                sb.append(cur);
            }
        }

        answer += Integer.parseInt(sb.toString());
        String b = br.readLine();
        sb = new StringBuilder();
        for(int i = 0; i < b.length(); i++){
            Character cur = b.charAt(i);
            if(Character.isDigit(cur)){
                sb.append(cur);
            }
        }

        answer += Integer.parseInt(sb.toString());
        System.out.print(answer);
    }
}