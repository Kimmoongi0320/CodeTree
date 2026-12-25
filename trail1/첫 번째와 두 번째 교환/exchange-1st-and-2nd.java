import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        char[] arr = str.toCharArray();

        char first = arr[0];
        char second = arr[1];

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == first) arr[i] = second;
            else if(str.charAt(i) == second) arr[i] = first;
        }

        System.out.print(String.valueOf(arr));
    }
}