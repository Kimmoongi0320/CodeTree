import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        char[] arr = str.toCharArray();

        char target = arr[1];
        char change = arr[0];

        for(int i = 0; i < str.length(); i++){
            if(arr[i] == target) arr[i] = change;
        }

        System.out.print(String.valueOf(arr));

    }
}