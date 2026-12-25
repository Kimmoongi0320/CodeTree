import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String a = br.readLine();
        String target = br.readLine();

        int count = 0;

        for(int i = 0 ; i < a.length()-1; i++){
            if(a.substring(i,i+2).equals(target)) count++;
        }

        System.out.print(count);
    }
}